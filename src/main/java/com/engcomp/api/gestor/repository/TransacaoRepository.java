package com.engcomp.api.gestor.repository;

import com.engcomp.api.gestor.model.TipoTransacao;
import com.engcomp.api.gestor.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

    List<Transacao> findByTipo(TipoTransacao tipo);

    List<Transacao> findByCategoriaId(Long categoriaId);

    //List<Transacao> findByDataBetween(LocalDateTime inicio, LocalDateTime fim);

    /*
    @Query("SELECT SUM(t.valor) FROM Transacao t WHERE t.tipo = :tipo AND t.data BETWEEN :inicio AND :fim")
    BigDecimal sumValorByTipoAndPeriodo(@Param("tipo") TipoTransacao tipo,
                                        @Param("inicio") LocalDateTime inicio,
                                        @Param("fim") LocalDateTime fim);

    @Query("SELECT t.categoria.nome, SUM(t.valor) FROM Transacao t WHERE t.tipo = :tipo AND t.data BETWEEN :inicio AND :fim GROUP BY t.categoria.nome")
    List<Object[]> sumValorByCategoriaAndTipo(@Param("tipo") TipoTransacao tipo,
                                              @Param("inicio") LocalDateTime inicio,
                                              @Param("fim") LocalDateTime fim);

    List<Transacao> findTop10ByOrderByDataDesc();
*/
}
