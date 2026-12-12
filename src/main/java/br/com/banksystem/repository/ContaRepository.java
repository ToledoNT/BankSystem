package br.com.banksystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.banksystem.model.Conta;

public interface ContaRepository extends JpaRepository<Conta, Long> {

    Optional<Conta> findByNumero(int numero);

    boolean existsByNumero(int numero);
}
