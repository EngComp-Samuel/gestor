package com.engcomp.api.gestor.dto;

import com.engcomp.api.gestor.model.TipoTransacao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CategoriaRequest {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotNull(message = "Tipo é obrigatório")
    private TipoTransacao tipo;

    private String descricao;

    // Construtor padrão
    public CategoriaRequest() {}

    // Construtor com todos os campos
    public CategoriaRequest(String nome, TipoTransacao tipo, String descricao) {
        this.nome = nome;
        this.tipo = tipo;
        this.descricao = descricao;
    }

    // Builder method
    public static CategoriaRequestBuilder builder() {
        return new CategoriaRequestBuilder();
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public TipoTransacao getTipo() { return tipo; }
    public void setTipo(TipoTransacao tipo) { this.tipo = tipo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    // Builder Class
    public static class CategoriaRequestBuilder {
        private String nome;
        private TipoTransacao tipo;
        private String descricao;

        public CategoriaRequestBuilder nome(String nome) {
            this.nome = nome;
            return this;
        }

        public CategoriaRequestBuilder tipo(TipoTransacao tipo) {
            this.tipo = tipo;
            return this;
        }

        public CategoriaRequestBuilder descricao(String descricao) {
            this.descricao = descricao;
            return this;
        }

        public CategoriaRequest build() {
            return new CategoriaRequest(this.nome, this.tipo, this.descricao);
        }
    }

    @Override
    public String toString() {
        return "CategoriaRequest{" +
                "nome='" + nome + '\'' +
                ", tipo=" + tipo +
                ", descricao='" + descricao + '\'' +
                '}';
    }

}
