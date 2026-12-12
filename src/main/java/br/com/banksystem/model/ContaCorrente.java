package br.com.banksystem.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("CORRENTE")
public class ContaCorrente extends Conta {

    public ContaCorrente() {
    }

    public ContaCorrente(int numero, Cliente cliente) {
        super(numero, cliente);
    }

    public ContaCorrente(int numero, Cliente cliente, BigDecimal saldo) {
        super(numero, cliente, saldo);
    }

    @Override
    public String getTipoConta() {
        return "Conta Corrente";
    }
}