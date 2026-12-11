package br.com.banksystem.model;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(int numero, Cliente cliente) {
        super(numero, cliente);
    }

    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }

    public ContaPoupanca(int numero, Cliente cliente, double saldo) {
    super(numero, cliente, saldo);
    }
}