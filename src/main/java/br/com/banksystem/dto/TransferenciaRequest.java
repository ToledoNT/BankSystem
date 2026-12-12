package br.com.banksystem.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TransferenciaRequest(

    @Positive(message = "A conta de origem deve ser válida")
    int numeroOrigem,

    @Positive(message = "A conta de destino deve ser válida")
    int numeroDestino,

    @NotNull(message = "O valor da transferência é obrigatório")
    @DecimalMin(value = "0.01", message = "O valor deve ser maior que zero")
    BigDecimal valor

) {}