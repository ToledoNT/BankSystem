package br.com.banksystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.banksystem.model.Transacao;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

    List<Transacao> findByContaOrigemNumeroOrContaDestinoNumeroOrderByDataDesc(
            int numeroOrigem,
            int numeroDestino
    );
}