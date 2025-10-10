package com.engcomp.api.gestor.controller;

import com.engcomp.api.gestor.dto.CategoriaRequest;
import com.engcomp.api.gestor.dto.CategoriaResponse;
import com.engcomp.api.gestor.model.Categoria;
import com.engcomp.api.gestor.model.TipoTransacao;
import com.engcomp.api.gestor.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping
    public ResponseEntity<CategoriaResponse> criarCategoria(@Valid @RequestBody CategoriaRequest categoriaRequest) {
        return ResponseEntity.ok(categoriaService.criarCategoria(categoriaRequest));
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponse>> listarCategorias() {
        return ResponseEntity.ok(categoriaService.listarCategorias());
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Categoria>> listarCategoriasPorTipo(@PathVariable TipoTransacao tipo) {
        return ResponseEntity.ok(categoriaService.listarCategoriasPorTipo(tipo));
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<Categoria> buscarPorNome(@PathVariable String nome) {
        Optional<Categoria> categoria = categoriaService.buscarPorNome(nome);
        return categoria.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCategoria(@PathVariable Long id) {
        categoriaService.deletarCategoria(id);
        return ResponseEntity.noContent().build();
    }


}
