package com.engcomp.api.gestor.mapper;

import com.engcomp.api.gestor.dto.TransacaoRequest;
import com.engcomp.api.gestor.dto.TransacaoResponse;
import com.engcomp.api.gestor.model.Categoria;
import com.engcomp.api.gestor.model.Transacao;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class TransacaoMapper {

    @Autowired
    protected CategoriaMapper categoriaMapper;

    @Mapping(source = "categoriaId", target = "categoria", qualifiedByName = "categoriaIdToCategoria")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "criadoEm", ignore = true)
    @Mapping(target = "atualizadoEm", ignore = true)
    public abstract Transacao toDomain(TransacaoRequest dto);

    @Mapping(source = "categoria.nome", target = "categoriaNome")
    @Mapping(source = "categoria.id", target = "categoriaId")
    @Mapping(target = "criadoEm", ignore = true)
    @Mapping(target = "atualizadoEm", ignore = true)
    public abstract TransacaoResponse toResponse(Transacao domain);

    @Named("categoriaIdToCategoria")
    protected Categoria categoriaIdToCategoria(Long categoriaId) {
        if (categoriaId == null) {
            return null;
        }
        Categoria categoria = new Categoria();
        categoria.setId(categoriaId);
        return categoria;
    }

}
