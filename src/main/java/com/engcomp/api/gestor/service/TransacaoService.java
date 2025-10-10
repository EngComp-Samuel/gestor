package com.engcomp.api.gestor.service;

import com.engcomp.api.gestor.dto.RelatorioResponse;
import com.engcomp.api.gestor.dto.TransacaoRequest;
import com.engcomp.api.gestor.model.Categoria;
import com.engcomp.api.gestor.model.TipoTransacao;
import com.engcomp.api.gestor.model.Transacao;
import com.engcomp.api.gestor.repository.CategoriaRepository;
import com.engcomp.api.gestor.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TransacaoService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public Transacao criarTransacao(TransacaoRequest request) {
        Categoria categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        TipoTransacao tipo = TipoTransacao.valueOf(request.getTipo().toUpperCase());

        Transacao transacao = new Transacao();
        transacao.setDescricao(request.getDescricao());
        transacao.setValor(request.getValor());
        transacao.setTipo(tipo);
        transacao.setCategoria(categoria);
        transacao.setTags(request.getTags());

        return transacaoRepository.save(transacao);
    }

    public List<Transacao> listarTransacoes() {
        return transacaoRepository.findAll();
    }

    public Transacao buscarPorId(Long id) {
        return transacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transação não encontrada"));
    }

    public void deletarTransacao(Long id) {
        transacaoRepository.deleteById(id);
    }

  /*

    public RelatorioResponse gerarRelatorioMensal(int ano, int mes) {
        LocalDateTime inicio = LocalDateTime.of(ano, mes, 1, 0, 0);
        LocalDateTime fim = LocalDateTime.of(ano, mes, LocalDate.of(ano, mes, 1).lengthOfMonth(), 23, 59, 59);

        BigDecimal totalReceitas = transacaoRepository.sumValorByTipoAndPeriodo(TipoTransacao.RECEITA, inicio, fim);
        BigDecimal totalDespesas = transacaoRepository.sumValorByTipoAndPeriodo(TipoTransacao.DESPESA, inicio, fim);

        totalReceitas = totalReceitas != null ? totalReceitas : BigDecimal.ZERO;
        totalDespesas = totalDespesas != null ? totalDespesas : BigDecimal.ZERO;

        RelatorioResponse relatorio = new RelatorioResponse();
        relatorio.setTotalReceitas(totalReceitas);
        relatorio.setTotalDespesas(totalDespesas);
        relatorio.setSaldo(totalReceitas.subtract(totalDespesas));

        // Receitas por categoria
        List<Object[]> receitasCategoria = transacaoRepository.sumValorByCategoriaAndTipo(TipoTransacao.RECEITA, inicio, fim);
        Map<String, BigDecimal> receitasMap = receitasCategoria.stream()
                .collect(Collectors.toMap(
                        obj -> (String) obj[0],
                        obj -> (BigDecimal) obj[1]
                ));
        relatorio.setReceitasPorCategoria(receitasMap);

        // Despesas por categoria
        List<Object[]> despesasCategoria = transacaoRepository.sumValorByCategoriaAndTipo(TipoTransacao.DESPESA, inicio, fim);
        Map<String, BigDecimal> despesasMap = despesasCategoria.stream()
                .collect(Collectors.toMap(
                        obj -> (String) obj[0],
                        obj -> (BigDecimal) obj[1]
                ));
        relatorio.setDespesasPorCategoria(despesasMap);

        // Últimas transações
        List<Transacao> ultimas = transacaoRepository.findTop10ByOrderByDataDesc();
        List<TransacaoResumo> ultimasResumo = ultimas.stream()
                .map(t -> new TransacaoResumo(t.getId(), t.getDescricao(), t.getValor(), t.getTipo(), t.getDataTransacao()))
                .collect(Collectors.toList());
        relatorio.setUltimasTransacoes(ultimasResumo);

        return relatorio;
    }*/

    /*
    public List<Transacao> transacoesPorPeriodo(LocalDate inicio, LocalDate fim) {
        LocalDateTime inicioDateTime = inicio.atStartOfDay();
        LocalDateTime fimDateTime = fim.atTime(LocalTime.MAX);
        return transacaoRepository.findByDataBetween(inicioDateTime, fimDateTime);
    }*/

}
