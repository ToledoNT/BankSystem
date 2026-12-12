package br.com.banksystem.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
import jakarta.persistence.OneToMany;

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

    @OneToMany(mappedBy = "contaOrigem")
    private List<Transacao> transacoes = new ArrayList<>();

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

    public List<Transacao> getTransacoes() {
        return Collections.unmodifiableList(transacoes);
    }

    @Override
    public void depositar(BigDecimal valor) {
        depositar(valor, "DEPOSITO");
    }

    public void depositar(BigDecimal valor, String tipo) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidacaoException(
                    "O valor do depósito deve ser maior que zero!"
            );
        }

        saldo = saldo.add(valor);
        transacoes.add(new Transacao(tipo, valor));

        System.out.println("Depósito realizado com sucesso!");
    }

    @Override
    public void sacar(BigDecimal valor) {
        sacar(valor, "SAQUE");
    }

    public void sacar(BigDecimal valor, String tipo) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidacaoException(
                    "O valor do saque deve ser maior que zero!"
            );
        }

        if (valor.compareTo(saldo) > 0) {
            throw new ValidacaoException("Saldo insuficiente!");
        }

        saldo = saldo.subtract(valor);
        transacoes.add(new Transacao(tipo, valor));

        System.out.println("Saque realizado com sucesso!");
    }

    public String getTipoConta() {
        return "Conta";
    }
}