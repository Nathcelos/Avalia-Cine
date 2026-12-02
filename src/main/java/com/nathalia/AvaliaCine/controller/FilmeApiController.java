
package com.nathalia.AvaliaCine.controller;

import com.nathalia.AvaliaCine.model.Filme;
import com.nathalia.AvaliaCine.model.Analise;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/filmes")
public class FilmeApiController {

    // Variáveis auxiliares
    private List<Filme> listaFilmes = new ArrayList<>();
    private List<Analise> listaAnalises = new ArrayList<>();

    private int proximoId = 1;
    private int proximoIdAnalise = 1;

    // Buscar todos os filmes com GET
    @GetMapping("")
    public List<Filme> buscarTodosFilmes() {
        return listaFilmes;
    }

    // Buscar filme pelo ID com GET
    @GetMapping("/{id}")
    public ResponseEntity<Filme> buscarFilmePorId(@PathVariable int id) {

        for (Filme filme : listaFilmes) {
            if (filme.getId() == id) {
                return ResponseEntity.ok(filme);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // Cadastrar novo filme com POST
    @PostMapping("")
    public ResponseEntity<Filme> cadastrarFilme(@RequestBody Filme filme) {

        filme.setId(proximoId++);
        listaFilmes.add(filme);

        return ResponseEntity.status(HttpStatus.CREATED).body(filme);
    }

    // Atualizar filme com PUT
    @PutMapping("/{id}")
    public ResponseEntity<Filme> atualizarFilme(
            @PathVariable int id,
            @RequestBody Filme filmeAtualizado) {

        for (Filme filme : listaFilmes) {

            if (filme.getId() == id) {

                if (filmeAtualizado.getTitulo() != null) {
                    filme.setTitulo(filmeAtualizado.getTitulo());
                }

                if (filmeAtualizado.getSinopse() != null) {
                    filme.setSinopse(filmeAtualizado.getSinopse());
                }

                if (filmeAtualizado.getGenero() != null) {
                    filme.setGenero(filmeAtualizado.getGenero());
                }

                if (filmeAtualizado.getAnoLancamento() != null) {
                    filme.setAnoLancamento(filmeAtualizado.getAnoLancamento());
                }

                return ResponseEntity.ok(filme);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // Deletar filme com DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarFilme(@PathVariable int id) {

        for (int i = 0; i < listaFilmes.size(); i++) {

            Filme filme = listaFilmes.get(i);

            if (filme.getId() == id) {
                listaFilmes.remove(i);
                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }

    // Buscar todas as análises com GET
    @GetMapping("/analises")
    public List<Analise> buscarTodasAnalises() {
        return listaAnalises;
    }

    // Buscar análise pelo ID com GET
    @GetMapping("/analises/{id}")
    public ResponseEntity<Analise> buscarAnalisePorId(@PathVariable int id) {

        for (Analise analise : listaAnalises) {

            if (analise.getId() == id) {
                return ResponseEntity.ok(analise);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // Cadastrar nova análise com POST
    @PostMapping("/analises")
    public ResponseEntity<Analise> cadastrarAnalise(
            @RequestBody Analise analise) {

        analise.setId(proximoIdAnalise++);
        listaAnalises.add(analise);

        return ResponseEntity.status(HttpStatus.CREATED).body(analise);
    }

    // Atualizar análise com PUT
    @PutMapping("/analises/{id}")
    public ResponseEntity<Analise> atualizarAnalise(
            @PathVariable int id,
            @RequestBody Analise analiseAtualizada) {

        for (Analise analise : listaAnalises) {

            if (analise.getId() == id) {

                if (analiseAtualizada.getFilme() != null) {
                    analise.setFilme(analiseAtualizada.getFilme());
                }

                if (analiseAtualizada.getAnalise() != null) {
                    analise.setAnalise(analiseAtualizada.getAnalise());
                }

                if (analiseAtualizada.getNota() != null) {
                    analise.setNota(analiseAtualizada.getNota());
                }

                return ResponseEntity.ok(analise);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // Deletar análise com DELETE
    @DeleteMapping("/analises/{id}")
    public ResponseEntity<Void> deletarAnalise(@PathVariable int id) {

        for (int i = 0; i < listaAnalises.size(); i++) {

            Analise analise = listaAnalises.get(i);

            if (analise.getId() == id) {
                listaAnalises.remove(i);
                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}
