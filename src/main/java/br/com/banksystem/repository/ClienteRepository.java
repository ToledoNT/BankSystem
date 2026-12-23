
package br.com.banksystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.banksystem.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByCpf(String cpf);

}