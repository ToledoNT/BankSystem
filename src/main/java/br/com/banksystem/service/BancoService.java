
package br.com.banksystem.service;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import br.com.banksystem.exception.ValidacaoException;
import br.com.banksystem.model.Cliente;
import br.com.banksystem.model.Conta;
import br.com.banksystem.model.Transacao;
import br.com.banksystem.model.ContaCorrente;
import br.com.banksystem.model.ContaPoupanca;
import br.com.banksystem.validation.CpfValidator;

public class BancoService {

    private Map<Integer, Conta> contas = new HashMap<>();

    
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

        contas.put(numero, conta);

        System.out.println("Conta criada com sucesso!");

    } catch (ValidacaoException e) {
        System.out.println("Erro: " + e.getMessage());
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

    try {
        conta.depositar(valor);
    } catch (ValidacaoException e) {
        System.out.println("Erro: " + e.getMessage());
    }
}

public void sacar(int numero, double valor) {

    Conta conta = buscarConta(numero);

    if (conta == null) {
        System.out.println("Conta não encontrada!");
        return;
    }

    try {
        conta.sacar(valor);
    } catch (ValidacaoException e) {
        System.out.println("Erro: " + e.getMessage());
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

        contaOrigem.sacar(valor, "TRANSFERENCIA ENVIADA");
        contaDestino.depositar(valor, "TRANSFERENCIA RECEBIDA");

        System.out.println("Transferência realizada com sucesso!");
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
}
