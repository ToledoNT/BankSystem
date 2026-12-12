package br.com.banksystem.interfaces;

import java.math.BigDecimal;

public interface OperacaoBancaria {

    void depositar(BigDecimal valor);

    void sacar(BigDecimal valor);
}