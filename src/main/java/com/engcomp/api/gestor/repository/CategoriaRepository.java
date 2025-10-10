package com.engcomp.api.gestor.repository;

import com.engcomp.api.gestor.model.Categoria;
import com.engcomp.api.gestor.model.TipoTransacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    Optional<Categoria> findByNome(String nome);

    List<Categoria> findByTipo(TipoTransacao tipo);

    boolean existsByNomeAndTipo(String nome, TipoTransacao tipo);

}
