package br.com.banksystem.dto;

import java.math.BigDecimal;

import br.com.banksystem.model.Conta;

public record ContaResponse(
        int numero,
        String nomeCliente,
        String cpf,
        String email,
        String tipo,
        BigDecimal saldo
) {
    public static ContaResponse fromEntity(Conta conta) {
        return new ContaResponse(
                conta.getNumero(),
                conta.getCliente().getNome(),
                conta.getCliente().getCpf(),
                conta.getCliente().getEmail(),
                conta.getTipoConta(),
                conta.getSaldo()
        );
    }
}