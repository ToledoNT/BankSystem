package br.com.banksystem.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record DepositoRequest(

    @NotNull(message = "O valor do depósito é obrigatório")
    @DecimalMin(value = "0.01", message = "O depósito deve ser maior que zero")
    BigDecimal valor

) {}