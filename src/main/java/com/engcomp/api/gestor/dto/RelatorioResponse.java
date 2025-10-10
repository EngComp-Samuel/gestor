package com.engcomp.api.gestor.dto;

import java.math.BigDecimal;
import java.util.Map;

public class RelatorioResponse {

    private BigDecimal totalReceitas;
    private BigDecimal totalDespesas;
    private BigDecimal saldo;
    private Map<String, BigDecimal> receitasPorCategoria;
    private Map<String, BigDecimal> despesasPorCategoria;
    //private List<TransacaoResumo> ultimasTransacoes;

    // Construtor, Getters e Setters
    public RelatorioResponse() {}

    // Getters e Setters
    public BigDecimal getTotalReceitas() { return totalReceitas; }
    public void setTotalReceitas(BigDecimal totalReceitas) { this.totalReceitas = totalReceitas; }
    public BigDecimal getTotalDespesas() { return totalDespesas; }
    public void setTotalDespesas(BigDecimal totalDespesas) { this.totalDespesas = totalDespesas; }
    public BigDecimal getSaldo() { return saldo; }
    public void setSaldo(BigDecimal saldo) { this.saldo = saldo; }
    public Map<String, BigDecimal> getReceitasPorCategoria() { return receitasPorCategoria; }
    public void setReceitasPorCategoria(Map<String, BigDecimal> receitasPorCategoria) { this.receitasPorCategoria = receitasPorCategoria; }
    public Map<String, BigDecimal> getDespesasPorCategoria() { return despesasPorCategoria; }
    public void setDespesasPorCategoria(Map<String, BigDecimal> despesasPorCategoria) { this.despesasPorCategoria = despesasPorCategoria; }
    //public List<TransacaoResumo> getUltimasTransacoes() { return ultimasTransacoes; }
    //public void setUltimasTransacoes(List<TransacaoResumo> ultimasTransacoes) { this.ultimasTransacoes = ultimasTransacoes; }

}
