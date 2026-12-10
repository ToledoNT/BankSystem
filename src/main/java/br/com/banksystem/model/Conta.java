
package br.com.banksystem.model;

import java.util.ArrayList;
import java.util.List;

public class Conta {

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
        return transacoes;
    }

    public void depositar(double valor) {
        depositar(valor, "DEPOSITO");
    }

    public void depositar(double valor, String tipo) {
        if (valor > 0) {
            saldo += valor;
            transacoes.add(new Transacao(tipo, valor));
            System.out.println("Depósito realizado com sucesso!");
        } else {
            System.out.println("Valor de depósito inválido!");
        }
    }

    public void sacar(double valor) {
        sacar(valor, "SAQUE");
    }

    public void sacar(double valor, String tipo) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido!");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente!");
        } else {
            saldo -= valor;
            transacoes.add(new Transacao(tipo, valor));
            System.out.println("Saque realizado com sucesso!");
        }
    }
}
