
package com.nathalia.AvaliaCine.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class FilmeController {

    // Exibir a página inicial
    @GetMapping({"/", "/index"})
    public String mostraIndex() {
        return "index";
    }

    // Exibir a página de filmes cadastrados
    @GetMapping("/listaFilmes")
    public String listarFilmes() {
        return "filmes";
    }

    // Exibir o formulário de cadastro de filmes
    @GetMapping("/cadastrarFilme")
    public String adicionarFilme() {
        return "cadastrarFilme";
    }

    // Exibir os detalhes de um filme
    @GetMapping("/detalhesFilme/{id}")
    public String detalhesFilme(@PathVariable int id, Model model) {
        
        model.addAttribute("filmeId", id);
        return "detalhesFilme";
}

}
