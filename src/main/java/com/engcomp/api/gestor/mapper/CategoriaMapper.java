package com.engcomp.api.gestor.mapper;

import com.engcomp.api.gestor.dto.CategoriaRequest;
import com.engcomp.api.gestor.dto.CategoriaResponse;
import com.engcomp.api.gestor.model.Categoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    /**
     * Converte CategoriaRequest para Categoria (Domain)
     * Ignora id, criadoEm e atualizadoEm pois são gerados automaticamente
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "criadoEm", ignore = true)
    @Mapping(target = "atualizadoEm", ignore = true)
    public abstract Categoria toDomain(CategoriaRequest dto);

    /**
     * Converte Categoria (Domain) para CategoriaResponse
     * Mapeia todos os campos diretamente
     */
    public abstract CategoriaResponse toResponse(Categoria domain);

    /**
     * Atualiza uma entidade Categoria a partir de CategoriaRequest
     * Ignora id, criadoEm e atualizadoEm pois não devem ser atualizados
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "criadoEm", ignore = true)
    @Mapping(target = "atualizadoEm", ignore = true)
    public abstract void updateDomainFromDto(CategoriaRequest dto, @org.mapstruct.MappingTarget Categoria domain);

    /**
     * Método default para criar CategoriaResponse usando builder pattern
     */
    /*CategoriaResponse toResponseWithBuilder(Categoria domain) {
        if (domain == null) {
            return null;
        }

        return CategoriaResponse.builder()
                .id(domain.getId())
                .nome(domain.getNome())
                .tipo(domain.getTipo())
                .descricao(domain.getDescricao())
                .criadoEm(domain.getCriadoEm())
                .atualizadoEm(domain.getAtualizadoEm())
                .build();
    }*/

    /**
     * Método default para criar Categoria a partir de CategoriaRequest usando builder pattern
     */
    /*Categoria toDomainWithBuilder(CategoriaRequest dto) {
        if (dto == null) {
            return null;
        }

        Categoria categoria = new Categoria();
        categoria.setNome(dto.getNome());
        categoria.setTipo(dto.getTipo());
        categoria.setDescricao(dto.getDescricao());
        return categoria;
    }*/
}
