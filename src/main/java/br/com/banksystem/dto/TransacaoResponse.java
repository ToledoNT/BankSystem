package br.com.banksystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import br.com.banksystem.model.Transacao;

public record TransacaoResponse(
        Long id,
        String tipo,
        BigDecimal valor,
        LocalDateTime data,
        int numeroContaOrigem,
        Integer numeroContaDestino
) {

    public static TransacaoResponse fromEntity(Transacao transacao) {
        return new TransacaoResponse(
                transacao.getId(),
                transacao.getTipo(),
                transacao.getValor(),
                transacao.getData(),
                transacao.getContaOrigem().getNumero(),
                transacao.getContaDestino() != null
                        ? transacao.getContaDestino().getNumero()
                        : null
        );
    }
}