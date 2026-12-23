package br.com.banksystem.controller;

import java.util.List;
import java.util.Map;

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
import br.com.banksystem.dto.SaqueRequest;
import br.com.banksystem.dto.TransacaoResponse;
import br.com.banksystem.dto.TransferenciaRequest;
import br.com.banksystem.model.Conta;
import br.com.banksystem.service.BancoService;

@RestController
@RequestMapping("/api/contas")
public class ContaController {

    private final BancoService bancoService;

    public ContaController(BancoService bancoService) {
        this.bancoService = bancoService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> criarConta(
            @Valid @RequestBody CriarContaRequest request) {

        bancoService.criarConta(
                request.numero(),
                request.nome(),
                request.cpf(),
                request.email(),
                request.tipo()
        );

        Map<String, Object> resposta = Map.of(
                "status", HttpStatus.CREATED.value(),
                "mensagem", "Conta criada com sucesso!",
                "numero", request.numero()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    @GetMapping("/{numero}")
    public ResponseEntity<ContaResponse> buscarConta(
            @PathVariable int numero) {

        Conta conta = bancoService.buscarConta(numero);

        return ResponseEntity.ok(ContaResponse.fromEntity(conta));
    }

    @PostMapping("/{numero}/depositos")
    public ResponseEntity<Map<String, String>> depositar(
            @PathVariable int numero,
            @Valid @RequestBody DepositoRequest request) {

        bancoService.depositar(numero, request.valor());

        return ResponseEntity.ok(
                Map.of("mensagem", "Depósito realizado com sucesso!")
        );
    }

    @PostMapping("/{numero}/saques")
    public ResponseEntity<Map<String, String>> sacar(
            @PathVariable int numero,
            @Valid @RequestBody SaqueRequest request) {

        bancoService.sacar(numero, request.valor());

        return ResponseEntity.ok(
                Map.of("mensagem", "Saque realizado com sucesso!")
        );
    }

    @PostMapping("/transferencias")
    public ResponseEntity<Map<String, String>> transferir(
            @Valid @RequestBody TransferenciaRequest request) {

        bancoService.transferir(
                request.numeroOrigem(),
                request.numeroDestino(),
                request.valor()
        );

        return ResponseEntity.ok(
                Map.of("mensagem", "Transferência realizada com sucesso!")
        );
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