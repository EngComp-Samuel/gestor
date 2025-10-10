package com.engcomp.api.gestor.controller;


import com.engcomp.api.gestor.dto.RelatorioResponse;
import com.engcomp.api.gestor.dto.TransacaoRequest;
import com.engcomp.api.gestor.model.Transacao;
import com.engcomp.api.gestor.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transacoes")
@CrossOrigin(origins = "*")
public class TransacaoController {

    @Autowired
    private TransacaoService transacaoService;

    @PostMapping
    public ResponseEntity<Transacao> criarTransacao(@Valid @RequestBody TransacaoRequest request) {
        Transacao transacao = transacaoService.criarTransacao(request);
        return ResponseEntity.ok(transacao);
    }

    @GetMapping
    public ResponseEntity<List<Transacao>> listarTransacoes() {
        return ResponseEntity.ok(transacaoService.listarTransacoes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transacao> buscarTransacao(@PathVariable Long id) {
        return ResponseEntity.ok(transacaoService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTransacao(@PathVariable Long id) {
        transacaoService.deletarTransacao(id);
        return ResponseEntity.noContent().build();
    }

    /*
    @GetMapping("/relatorio/mensal")
    public ResponseEntity<RelatorioResponse> relatorioMensal(
            @RequestParam int ano,
            @RequestParam int mes) {
        return ResponseEntity.ok(transacaoService.gerarRelatorioMensal(ano, mes));
    }

    @GetMapping("/periodo")
    public ResponseEntity<List<Transacao>> transacoesPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {
        return ResponseEntity.ok(transacaoService.transacoesPorPeriodo(inicio, fim));
    }
*/


}
