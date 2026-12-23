package br.com.banksystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import br.com.banksystem.dto.ContaResponse;
import br.com.banksystem.dto.CriarContaRequest;
import br.com.banksystem.dto.DepositoRequest;
import br.com.banksystem.exception.ValidacaoException;
import br.com.banksystem.model.Conta;
import br.com.banksystem.service.BancoService;
import java.util.List;

import br.com.banksystem.dto.TransacaoResponse;
import br.com.banksystem.dto.TransferenciaRequest;
import br.com.banksystem.dto.SaqueRequest;

@RestController
@RequestMapping("/api/contas")
public class ContaController {

    private final BancoService bancoService;

    public ContaController(BancoService bancoService) {
        this.bancoService = bancoService;
    }

    @PostMapping
    public ResponseEntity<String> criarConta(
            @Valid @RequestBody CriarContaRequest request) {

        bancoService.criarConta(
                request.numero(),
                request.nome(),
                request.cpf(),
                request.email(),
                request.tipo()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Conta criada com sucesso!");
    }

    @GetMapping("/{numero}")
    public ResponseEntity<ContaResponse> buscarConta(
            @PathVariable int numero) {

        Conta conta = bancoService.buscarConta(numero);

        if (conta == null) {
            throw new ValidacaoException("Conta não encontrada!");
        }

        return ResponseEntity.ok(ContaResponse.fromEntity(conta));
    }

    @PostMapping("/{numero}/depositos")
    public ResponseEntity<String> depositar(
            @PathVariable int numero,
            @Valid @RequestBody DepositoRequest request) {

        bancoService.depositar(numero, request.valor());

        return ResponseEntity.ok("Depósito realizado com sucesso!");
    }

    @PostMapping("/{numero}/saques")
public ResponseEntity<String> sacar(
        @PathVariable int numero,
        @Valid @RequestBody SaqueRequest request) {

    bancoService.sacar(numero, request.valor());

    return ResponseEntity.ok("Saque realizado com sucesso!");
}

@PostMapping("/transferencias")
public ResponseEntity<String> transferir(
        @Valid @RequestBody TransferenciaRequest request) {

    bancoService.transferir(
            request.numeroOrigem(),
            request.numeroDestino(),
            request.valor()
    );

    return ResponseEntity.ok("Transferência realizada com sucesso!");
}

@GetMapping("/{numero}/extrato")
public ResponseEntity<List<TransacaoResponse>> buscarExtrato(
        @PathVariable int numero) {

    List<TransacaoResponse> extrato = bancoService.buscarExtrato(numero)
            .stream()
            .map(TransacaoResponse::fromEntity)
            .toList();

    return ResponseEntity.ok(extrato);
    }
}