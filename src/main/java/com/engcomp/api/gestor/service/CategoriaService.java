package com.engcomp.api.gestor.service;

import com.engcomp.api.gestor.dto.CategoriaRequest;
import com.engcomp.api.gestor.dto.CategoriaResponse;
import com.engcomp.api.gestor.mapper.CategoriaMapper;
import com.engcomp.api.gestor.model.Categoria;
import com.engcomp.api.gestor.model.TipoTransacao;
import com.engcomp.api.gestor.repository.CategoriaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private CategoriaMapper categoriaMapper;

    public CategoriaResponse criarCategoria(CategoriaRequest categoriaRequest) {
        if (categoriaRepository.existsByNomeAndTipo(categoriaRequest.getNome(), categoriaRequest.getTipo())) {
            throw new RuntimeException("Categoria já existe para este tipo");
        }

        // Converter DTO para Domain
        Categoria categoria = categoriaMapper.toDomain(categoriaRequest);

        // Salvar
        Categoria savedCategoria = categoriaRepository.save(categoria);

        // Converter Domain para Response DTO
        return categoriaMapper.toResponse(savedCategoria);

        //return categoriaRepository.save(categoria);
    }

    @Transactional
    public List<CategoriaResponse> listarCategorias() {
        return categoriaRepository.findAll()
                .stream()
                .map(categoriaMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public CategoriaResponse buscarPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        return categoriaMapper.toResponse(categoria);
    }

    public CategoriaResponse atualizarCategoria(Long id, CategoriaRequest request) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        // Atualizar entidade a partir do DTO
        categoriaMapper.updateDomainFromDto(request, categoria);

        // Salvar atualizações
        Categoria updatedCategoria = categoriaRepository.save(categoria);

        return categoriaMapper.toResponse(updatedCategoria);
    }

    public void deletarCategoria(Long id) {
        categoriaRepository.deleteById(id);
    }

    @Transactional
    public List<CategoriaResponse> listarCategoriasPorTipo(String tipo) {
        return categoriaRepository.findByTipo(TipoTransacao.valueOf(tipo.toUpperCase()))
                .stream()
                .map(categoriaMapper::toResponse)
                .collect(Collectors.toList());
    }



    /*public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }*/

    public List<Categoria> listarCategoriasPorTipo(TipoTransacao tipo) {
        return categoriaRepository.findByTipo(tipo);
    }

    public Optional<Categoria> buscarPorNome(String nome) {
        return categoriaRepository.findByNome(nome);
    }

    /*public void deletarCategoria(Long id) {
        categoriaRepository.deleteById(id);
    }*/

}
