package br.com.banksystem.service;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.banksystem.exception.ValidacaoException;
import br.com.banksystem.model.Cliente;
import br.com.banksystem.model.Conta;
import br.com.banksystem.model.ContaCorrente;
import br.com.banksystem.model.ContaPoupanca;
import br.com.banksystem.model.Transacao;
import br.com.banksystem.repository.ClienteRepository;
import br.com.banksystem.repository.ContaRepository;
import br.com.banksystem.repository.TransacaoRepository;
import br.com.banksystem.validation.CpfValidator;

@Service
public class BancoService {

    private final ClienteRepository clienteRepository;
    private final ContaRepository contaRepository;
    private final TransacaoRepository transacaoRepository;

    public BancoService(
            ClienteRepository clienteRepository,
            ContaRepository contaRepository,
            TransacaoRepository transacaoRepository) {

        this.clienteRepository = clienteRepository;
        this.contaRepository = contaRepository;
        this.transacaoRepository = transacaoRepository;
    }

   
@Transactional
public void criarConta(int numero, String nome, String cpf, String email, int tipo) {

    if (numero <= 0) {
        throw new ValidacaoException("O número da conta deve ser maior que zero!");
    }

    if (contaRepository.existsByNumero(numero)) {
        throw new ValidacaoException("Essa conta já existe!");
    }

    if (!CpfValidator.validar(cpf)) {
        throw new ValidacaoException("CPF inválido!");
    }

    String cpfNormalizado = cpf.replaceAll("[^0-9]", "");

    if (clienteRepository.existsByCpf(cpfNormalizado)) {
        throw new ValidacaoException("Esse CPF já está cadastrado!");
    }

    Cliente cliente = new Cliente(nome, cpfNormalizado, email);

    Conta conta;

    if (tipo == 1) {
        conta = new ContaCorrente(numero, cliente);
    } else if (tipo == 2) {
        conta = new ContaPoupanca(numero, cliente);
    } else {
        throw new ValidacaoException("Tipo de conta inválido!");
    }

    clienteRepository.save(cliente);
    contaRepository.save(conta);
}

    @Transactional(readOnly = true)
    public Conta buscarConta(int numero) {
        return contaRepository.findByNumero(numero).orElse(null);
    }

    @Transactional(readOnly = true)
    public void consultarSaldo(int numero) {

        Conta conta = buscarConta(numero);

        if (conta == null) {
            throw new ValidacaoException("Conta não encontrada!");
        }

        System.out.println("Saldo: R$ " + conta.getSaldo().toPlainString());
    }

    @Transactional
    public void depositar(int numero, BigDecimal valor) {

        Conta conta = buscarConta(numero);

        if (conta == null) {
            throw new ValidacaoException("Conta não encontrada!");
        }

        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidacaoException("O valor do depósito deve ser maior que zero!");
        }

        conta.depositar(valor);
        contaRepository.save(conta);

        Transacao transacao = new Transacao("DEPOSITO", valor);
        transacao.setContaOrigem(conta);

        transacaoRepository.save(transacao);
    }

    @Transactional
    public void sacar(int numero, BigDecimal valor) {

        Conta conta = buscarConta(numero);

        if (conta == null) {
            throw new ValidacaoException("Conta não encontrada!");
        }

        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidacaoException("O valor do saque deve ser maior que zero!");
        }

        if (valor.compareTo(conta.getSaldo()) > 0) {
            throw new ValidacaoException("Saldo insuficiente!");
        }

        conta.sacar(valor);
        contaRepository.save(conta);

        Transacao transacao = new Transacao("SAQUE", valor);
        transacao.setContaOrigem(conta);

        transacaoRepository.save(transacao);
    }

    @Transactional
    public void transferir(int origem, int destino, BigDecimal valor) {

        Conta contaOrigem = buscarConta(origem);
        Conta contaDestino = buscarConta(destino);

        if (contaOrigem == null || contaDestino == null) {
            throw new ValidacaoException("Uma das contas não foi encontrada!");
        }

        if (origem == destino) {
            throw new ValidacaoException("Não é possível transferir para a mesma conta!");
        }

        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0
                || valor.compareTo(contaOrigem.getSaldo()) > 0) {
            throw new ValidacaoException("Valor inválido ou saldo insuficiente!");
        }

        contaOrigem.sacar(valor);
        contaDestino.depositar(valor);

        contaRepository.save(contaOrigem);
        contaRepository.save(contaDestino);

        Transacao transacao = new Transacao("TRANSFERENCIA", valor);
        transacao.setContaOrigem(contaOrigem);
        transacao.setContaDestino(contaDestino);

        transacaoRepository.save(transacao);
    }

    @Transactional(readOnly = true)
    public void exibirExtrato(int numero) {

        Conta conta = buscarConta(numero);

        if (conta == null) {
            throw new ValidacaoException("Conta não encontrada!");
        }

        List<Transacao> transacoes =
                transacaoRepository
                        .findByContaOrigemNumeroOrContaDestinoNumeroOrderByDataDesc(
                                numero, numero
                        );

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        System.out.println("\n================================");
        System.out.println("         EXTRATO BANCARIO");
        System.out.println("================================");
        System.out.println("Cliente: " + conta.getCliente().getNome());
        System.out.println("Conta: " + conta.getNumero());
        System.out.println("--------------------------------");

        if (transacoes.isEmpty()) {

            System.out.println("Nenhuma movimentação encontrada.");

        } else {

            for (Transacao transacao : transacoes) {

                System.out.println("Tipo: " + transacao.getTipo());

                System.out.println(
                        "Valor: R$ " + transacao.getValor().toPlainString()
                );

                System.out.println(
                        "Data: " + transacao.getData().format(formato)
                );

                System.out.println("--------------------------------");
            }
        }

        System.out.println("Saldo atual: R$ " + conta.getSaldo().toPlainString());
        System.out.println("================================");
    }

@Transactional(readOnly = true)
public List<Transacao> buscarExtrato(int numero) {

    Conta conta = buscarConta(numero);

    if (conta == null) {
        throw new ValidacaoException("Conta não encontrada!");
    }

    return transacaoRepository
            .findByContaOrigemNumeroOrContaDestinoNumeroOrderByDataDesc(
                    numero, numero
            );
}

}