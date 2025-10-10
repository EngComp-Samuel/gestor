package com.engcomp.api.gestor.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class TransacaoRequest {

    @NotBlank(message = "Descrição é obrigatória")
    private String descricao;

    @NotNull(message = "Valor é obrigatório")
    @Positive(message = "Valor deve ser positivo")
    private BigDecimal valor;

    @NotNull(message = "Tipo é obrigatório")
    private String tipo;

    @NotNull(message = "Categoria é obrigatória")
    private Long categoriaId;

    @NotNull(message = "Data da transação é obrigatório")
    private LocalDateTime dataTransacao;

    private String tags;

    // Getters e Setters
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }
    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }
    public LocalDateTime getDataTransacao() {
        return dataTransacao;
    }

    public void setDataTransacao(LocalDateTime dataTransacao) {
        this.dataTransacao = dataTransacao;
    }
    /**
     * Ao adicionar uma tag, seguir o seguinte padrão:
     *
     * // EXEMPLOS DE USO DE TAGS:
     *
     * // Alimentação
     * Transacao: "Supermercado Extra"
     * Categoria: "Alimentação"
     * Tags: "supermercado, mensal, essencial, cartao-credito"
     *
     * // Lazer
     * Transacao: "Cinema com amigos"
     * Categoria: "Lazer"
     * Tags: "entretenimento, social, final-de-semana, parcelado"
     *
     * // Saúde
     * Transacao: "Consulta cardiologista"
     * Categoria: "Saúde"
     * Tags: "medico, especialista, plano-de-saude, urgente"
     *
     * // Transporte
     * Transacao: "Combustível Shell"
     * Categoria: "Transporte"
     * Tags: "combustivel, carro, trabalho, recorrente"
     *
     *
     * //Receita
     * Transacao : "Salário fixo do mês"
     * Categoria: "Receita"
     * Tags: "salário, renda-fixa, trabalho, fonte-principal"
     *
     *
     *
     */
}
