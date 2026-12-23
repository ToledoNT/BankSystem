package br.com.banksystem.model;

import java.math.BigDecimal;

import br.com.banksystem.interfaces.OperacaoBancaria;
import br.com.banksystem.exception.ValidacaoException;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.DiscriminatorColumn;

@Entity
@Table(name = "contas")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo", length = 20)
public abstract class Conta implements OperacaoBancaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private int numero;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Column(precision = 15, scale = 2, nullable = false)
    private BigDecimal saldo;

    public Conta() {
    }

    public Conta(int numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = BigDecimal.ZERO;
    }

    public Conta(int numero, Cliente cliente, BigDecimal saldo) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = saldo;
    }

    public Long getId() {
        return id;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    @Override
    public void depositar(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidacaoException(
                    "O valor do depósito deve ser maior que zero!"
            );
        }

        saldo = saldo.add(valor);
    }

    @Override
    public void sacar(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidacaoException(
                    "O valor do saque deve ser maior que zero!"
            );
        }

        if (valor.compareTo(saldo) > 0) {
            throw new ValidacaoException("Saldo insuficiente!");
        }

        saldo = saldo.subtract(valor);
    }

    public String getTipoConta() {
        return "Conta";
    }
}