package com.engcomp.api.gestor.dto;

import com.engcomp.api.gestor.model.TipoTransacao;

import java.time.LocalDateTime;

public class CategoriaResponse {

    private Long id;
    private String nome;
    private TipoTransacao tipo;
    private String descricao;
    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;

    // Construtor padrão
    public CategoriaResponse() {}

    // Construtor com todos os campos
    public CategoriaResponse(Long id, String nome, TipoTransacao tipo, String descricao,
                             LocalDateTime criadoEm, LocalDateTime atualizadoEm) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.descricao = descricao;
        this.criadoEm = criadoEm;
        this.atualizadoEm = atualizadoEm;
    }

    // Builder method
    public static CategoriaResponseBuilder builder() {
        return new CategoriaResponseBuilder();
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public TipoTransacao getTipo() { return tipo; }
    public void setTipo(TipoTransacao tipo) { this.tipo = tipo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDateTime getCriadoEm() { return criadoEm; }
    public void setCriadoEm(LocalDateTime criadoEm) { this.criadoEm = criadoEm; }

    public LocalDateTime getAtualizadoEm() { return atualizadoEm; }
    public void setAtualizadoEm(LocalDateTime atualizadoEm) { this.atualizadoEm = atualizadoEm; }

    // Builder Class
    public static class CategoriaResponseBuilder {
        private Long id;
        private String nome;
        private TipoTransacao tipo;
        private String descricao;
        private LocalDateTime criadoEm;
        private LocalDateTime atualizadoEm;

        public CategoriaResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public CategoriaResponseBuilder nome(String nome) {
            this.nome = nome;
            return this;
        }

        public CategoriaResponseBuilder tipo(TipoTransacao tipo) {
            this.tipo = tipo;
            return this;
        }

        public CategoriaResponseBuilder descricao(String descricao) {
            this.descricao = descricao;
            return this;
        }

        public CategoriaResponseBuilder criadoEm(LocalDateTime criadoEm) {
            this.criadoEm = criadoEm;
            return this;
        }

        public CategoriaResponseBuilder atualizadoEm(LocalDateTime atualizadoEm) {
            this.atualizadoEm = atualizadoEm;
            return this;
        }

        public CategoriaResponse build() {
            return new CategoriaResponse(
                    this.id, this.nome, this.tipo, this.descricao,
                    this.criadoEm, this.atualizadoEm
            );
        }
    }

    @Override
    public String toString() {
        return "CategoriaResponse{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", tipo=" + tipo +
                ", descricao='" + descricao + '\'' +
                ", criadoEm=" + criadoEm +
                ", atualizadoEm=" + atualizadoEm +
                '}';
    }


}
