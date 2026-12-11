package br.com.banksystem.model;

public class ContaCorrente extends Conta {

    public ContaCorrente(int numero, Cliente cliente) {
        super(numero, cliente);
    }

    @Override
    public String getTipoConta() {
        return "Conta Corrente";
    }

    public ContaCorrente(int numero, Cliente cliente, double saldo) {
    super(numero, cliente, saldo);
}
}