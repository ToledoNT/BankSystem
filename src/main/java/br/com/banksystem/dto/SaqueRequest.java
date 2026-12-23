package br.com.banksystem.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record SaqueRequest(

    @NotNull(message = "O valor do saque é obrigatório")
    @DecimalMin(value = "0.01", message = "O saque deve ser maior que zero")
    BigDecimal valor

) {}