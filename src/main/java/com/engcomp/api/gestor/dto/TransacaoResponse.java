package com.engcomp.api.gestor.dto;

import com.engcomp.api.gestor.model.TipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransacaoResponse {


    private Long id;
    private String descricao;
    private BigDecimal valor;
    private TipoTransacao tipo;
    private Long categoriaId;
    private String categoriaNome;
    private LocalDateTime dataTransacao;
    private String tags;
    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;

    // Construtor padrão
    public TransacaoResponse() {}

    // Construtor com todos os campos
    public TransacaoResponse(Long id, String descricao, BigDecimal valor, TipoTransacao tipo,
                             Long categoriaId, String categoriaNome,
                             LocalDateTime dataTransacao, String tags, LocalDateTime criadoEm, LocalDateTime atualizadoEm) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
        this.categoriaId = categoriaId;
        this.categoriaNome = categoriaNome;
        this.dataTransacao = dataTransacao;
        this.tags = tags;
        this.criadoEm = criadoEm;
        this.atualizadoEm = atualizadoEm;
    }

    // Builder method
    public static TransacaoResponseBuilder builder() {
        return new TransacaoResponseBuilder();
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }

    public TipoTransacao getTipo() { return tipo; }
    public void setTipo(TipoTransacao tipo) { this.tipo = tipo; }

    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }

    public String getCategoriaNome() { return categoriaNome; }
    public void setCategoriaNome(String categoriaNome) { this.categoriaNome = categoriaNome; }

    public LocalDateTime getDataTransacao() { return dataTransacao; }
    public void setDataTransacao(LocalDateTime dataTransacao) { this.dataTransacao = dataTransacao; }

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }

    public LocalDateTime getCriadoEm() { return criadoEm; }
    public void setCriadoEm(LocalDateTime criadoEm) { this.criadoEm = criadoEm; }

    public LocalDateTime getAtualizadoEm() { return atualizadoEm; }
    public void setAtualizadoEm(LocalDateTime atualizadoEm) { this.atualizadoEm = atualizadoEm; }

    // Builder Class
    public static class TransacaoResponseBuilder {
        private Long id;
        private String descricao;
        private BigDecimal valor;
        private TipoTransacao tipo;
        private Long categoriaId;
        private String categoriaNome;
        private LocalDateTime dataTransacao;
        private String tags;
        private LocalDateTime criadoEm;
        private LocalDateTime atualizadoEm;

        public TransacaoResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public TransacaoResponseBuilder descricao(String descricao) {
            this.descricao = descricao;
            return this;
        }

        public TransacaoResponseBuilder valor(BigDecimal valor) {
            this.valor = valor;
            return this;
        }

        public TransacaoResponseBuilder tipo(TipoTransacao tipo) {
            this.tipo = tipo;
            return this;
        }

        public TransacaoResponseBuilder categoriaId(Long categoriaId) {
            this.categoriaId = categoriaId;
            return this;
        }

        public TransacaoResponseBuilder categoriaNome(String categoriaNome) {
            this.categoriaNome = categoriaNome;
            return this;
        }

        public TransacaoResponseBuilder dataTransacao(LocalDateTime dataTransacao) {
            this.dataTransacao = dataTransacao;
            return this;
        }

        public TransacaoResponseBuilder tags(String tags) {
            this.tags = tags;
            return this;
        }

        public TransacaoResponseBuilder criadoEm(LocalDateTime criadoEm) {
            this.criadoEm = criadoEm;
            return this;
        }

        public TransacaoResponseBuilder atualizadoEm(LocalDateTime atualizadoEm) {
            this.atualizadoEm = atualizadoEm;
            return this;
        }

        public TransacaoResponse build() {
            return new TransacaoResponse(
                    this.id, this.descricao, this.valor, this.tipo,
                    this.categoriaId, this.categoriaNome,
                    this.dataTransacao, this.tags, this.criadoEm, this.atualizadoEm
            );
        }
    }

    @Override
    public String toString() {
        return "TransacaoResponse{" +
                "id=" + id +
                ", descricao='" + descricao + '\'' +
                ", valor=" + valor +
                ", tipo=" + tipo +
                ", categoriaId=" + categoriaId +
                ", categoriaNome='" + categoriaNome + '\'' +
                ", dataTransacao=" + dataTransacao +
                ", tags='" + tags + '\'' +
                ", criadoEm=" + criadoEm +
                ", atualizadoEm=" + atualizadoEm +
                '}';
    }


}
