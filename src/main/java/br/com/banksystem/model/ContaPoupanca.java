package br.com.banksystem.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("POUPANCA")
public class ContaPoupanca extends Conta {

    public ContaPoupanca() {
    }

    public ContaPoupanca(int numero, Cliente cliente) {
        super(numero, cliente);
    }

    public ContaPoupanca(int numero, Cliente cliente, BigDecimal saldo) {
        super(numero, cliente, saldo);
    }

    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }
}