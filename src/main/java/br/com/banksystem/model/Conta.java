package br.com.banksystem.model;

import java.util.ArrayList;
import java.util.List;

import br.com.banksystem.interfaces.OperacaoBancaria;
import br.com.banksystem.exception.ValidacaoException;
import java.util.Collections;

public class Conta implements OperacaoBancaria {

    private int numero;
    private Cliente cliente;
    private double saldo;
    private List<Transacao> transacoes = new ArrayList<>();

    public Conta(int numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = 0.0;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public List<Transacao> getTransacoes() {
    return Collections.unmodifiableList(transacoes);
}

    @Override
    public void depositar(double valor) {
        depositar(valor, "DEPOSITO");
    }

    public void depositar(double valor, String tipo) {

        if (valor <= 0) {
            throw new ValidacaoException(
                "O valor do depósito deve ser maior que zero!"
            );
        }

        saldo += valor;
        transacoes.add(new Transacao(tipo, valor));

        System.out.println("Depósito realizado com sucesso!");
    }

    @Override
    public void sacar(double valor) {
        sacar(valor, "SAQUE");
    }

    public void sacar(double valor, String tipo) {

        if (valor <= 0) {
            throw new ValidacaoException(
                "O valor do saque deve ser maior que zero!"
            );
        }

        if (valor > saldo) {
            throw new ValidacaoException("Saldo insuficiente!");
        }

        saldo -= valor;
        transacoes.add(new Transacao(tipo, valor));

        System.out.println("Saque realizado com sucesso!");
    }

    public String getTipoConta() {
        return "Conta";
    }

    public Conta(int numero, Cliente cliente, double saldo) {
    this.numero = numero;
    this.cliente = cliente;
    this.saldo = saldo;
    }
}