
package br.com.banksystem.service;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.sql.Connection;
import java.sql.SQLException;

import br.com.banksystem.database.DatabaseConnection;
import br.com.banksystem.exception.ValidacaoException;
import br.com.banksystem.model.Cliente;
import br.com.banksystem.model.Conta;
import br.com.banksystem.model.Transacao;
import br.com.banksystem.model.ContaCorrente;
import br.com.banksystem.model.ContaPoupanca;
import br.com.banksystem.repository.ClienteRepository;
import br.com.banksystem.repository.ContaRepository;
import br.com.banksystem.repository.TransacaoRepository;
import br.com.banksystem.validation.CpfValidator;

public class BancoService {

    private Map<Integer, Conta> contas = new HashMap<>();

    private ClienteRepository clienteRepository = new ClienteRepository();
    private ContaRepository contaRepository = new ContaRepository();
    private TransacaoRepository transacaoRepository = new TransacaoRepository();

    public void criarConta(int numero, String nome, String cpf, String email, int tipo) {

        try {

            if (numero <= 0) {
                throw new ValidacaoException("O número da conta deve ser maior que zero!");
            }

            if (contas.containsKey(numero)) {
                throw new ValidacaoException("Essa conta já existe!");
            }

            if (!CpfValidator.validar(cpf)) {
                throw new ValidacaoException("CPF inválido!");
            }

            Cliente cliente = new Cliente(nome, cpf, email);

            Conta conta;

            if (tipo == 1) {
                conta = new ContaCorrente(numero, cliente);
            } else if (tipo == 2) {
                conta = new ContaPoupanca(numero, cliente);
            } else {
                throw new ValidacaoException("Tipo de conta inválido!");
            }

            try (Connection connection = DatabaseConnection.getConnection()) {

                connection.setAutoCommit(false);

                try {

                    long clienteId = clienteRepository.salvar(connection, cliente);

                    contaRepository.salvar(connection, conta, clienteId);

                    connection.commit();

                    contas.put(numero, conta);

                    System.out.println("Conta criada com sucesso!");

                } catch (SQLException e) {

                    connection.rollback();
                    throw e;
                }
            }

        } catch (ValidacaoException e) {

            System.out.println("Erro: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("Erro ao salvar conta no banco: " + e.getMessage());
        }
    }

    public Conta buscarConta(int numero) {
        return contas.get(numero);
    }

    public void consultarSaldo(int numero) {

        Conta conta = buscarConta(numero);

        if (conta == null) {
            System.out.println("Conta não encontrada!");
            return;
        }

        System.out.printf("Saldo: R$ %.2f%n", conta.getSaldo());
    }

    public void depositar(int numero, double valor) {

        Conta conta = buscarConta(numero);

        if (conta == null) {
            System.out.println("Conta não encontrada!");
            return;
        }

        if (valor <= 0) {
            System.out.println("O valor do depósito deve ser maior que zero!");
            return;
        }

        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                Transacao transacao = new Transacao("DEPOSITO", valor);

                contaRepository.atualizarSaldo(
                        connection, numero, conta.getSaldo() + valor
                );

                transacaoRepository.salvar(connection, transacao, numero);

                connection.commit();

                conta.depositar(valor);

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Erro ao realizar depósito: " + e.getMessage());
        }
    }

    public void sacar(int numero, double valor) {

        Conta conta = buscarConta(numero);

        if (conta == null) {
            System.out.println("Conta não encontrada!");
            return;
        }

        if (valor <= 0) {
            System.out.println("O valor do saque deve ser maior que zero!");
            return;
        }

        if (valor > conta.getSaldo()) {
            System.out.println("Saldo insuficiente!");
            return;
        }

        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                Transacao transacao = new Transacao("SAQUE", valor);

                contaRepository.atualizarSaldo(
                        connection, numero, conta.getSaldo() - valor
                );

                transacaoRepository.salvar(connection, transacao, numero);

                connection.commit();

                conta.sacar(valor);

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Erro ao realizar saque: " + e.getMessage());
        }
    }

    public void transferir(int origem, int destino, double valor) {

        Conta contaOrigem = buscarConta(origem);
        Conta contaDestino = buscarConta(destino);

        if (contaOrigem == null || contaDestino == null) {
            System.out.println("Uma das contas não foi encontrada!");
            return;
        }

        if (origem == destino) {
            System.out.println("Não é possível transferir para a mesma conta!");
            return;
        }

        if (valor <= 0 || valor > contaOrigem.getSaldo()) {
            System.out.println("Valor inválido ou saldo insuficiente!");
            return;
        }

        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                Transacao transacao = new Transacao("TRANSFERENCIA", valor);

                contaRepository.atualizarSaldo(
                        connection, origem, contaOrigem.getSaldo() - valor
                );

                contaRepository.atualizarSaldo(
                        connection, destino, contaDestino.getSaldo() + valor
                );

                transacaoRepository.salvarTransferencia(
                        connection, transacao, origem, destino
                );

                connection.commit();

                contaOrigem.sacar(valor, "TRANSFERENCIA ENVIADA");
                contaDestino.depositar(valor, "TRANSFERENCIA RECEBIDA");

                System.out.println("Transferência realizada com sucesso!");

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Erro ao realizar transferência: " + e.getMessage());
        }
    }

    public void exibirExtrato(int numero) {

        Conta conta = buscarConta(numero);

        if (conta == null) {
            System.out.println("Conta não encontrada!");
            return;
        }

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        System.out.println("\n================================");
        System.out.println("         EXTRATO BANCARIO");
        System.out.println("================================");
        System.out.println("Cliente: " + conta.getCliente().getNome());
        System.out.println("Conta: " + conta.getNumero());
        System.out.println("--------------------------------");

        if (conta.getTransacoes().isEmpty()) {

            System.out.println("Nenhuma movimentação encontrada.");

        } else {

            for (Transacao transacao : conta.getTransacoes()) {

                System.out.println("Tipo: " + transacao.getTipo());

                System.out.printf(
                        "Valor: R$ %.2f%n",
                        transacao.getValor()
                );

                System.out.println(
                        "Data: " + transacao.getData().format(formato)
                );

                System.out.println("--------------------------------");
            }
        }

        System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
        System.out.println("================================");
    }
    public void carregarContas() throws SQLException {

    List<Conta> contasSalvas = contaRepository.listarTodas();

    for (Conta conta : contasSalvas) {
        contas.put(conta.getNumero(), conta);
    }

    System.out.println(contas.size() + " conta(s) carregada(s) do banco de dados.");
    }
}