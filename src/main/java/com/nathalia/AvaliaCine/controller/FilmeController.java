
package com.nathalia.AvaliaCine.controller;

import com.nathalia.AvaliaCine.model.Analise;
import com.nathalia.AvaliaCine.model.Filme;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
/**
 * Controller responsável pelo gerenciamento de filmes e análises,
 * controlando as requisições e direcionando para as respectivas páginas.
 */
public class FilmeController {
    // Listas utilizadas para armazenar os filmes e análises em memória
    private List<Filme> listaFilmes = new ArrayList();
    private List<Analise> listaAnalises = new ArrayList<>();
    
    // Exibe a página inicial do sistema
    @GetMapping("/index")
    public String mostraIndex(){
        return "index";
    }

    // Lista os filmes cadastrados e disponibiliza os dados para a página
    @GetMapping("/filmes")
    public String listarFilmes(Model model){
        
        model.addAttribute("listaFilmes", listaFilmes);
        return "filmes";
    }
    
    // Exibe o formulário de cadastro de filmes
    @GetMapping("/cadastrarFilme")
    public String adicionarFilme(Model model){
        
        model.addAttribute("filme", new Filme());
        return "cadastrarFilme";
    }
    
    // Recebe os dados do formulário e adiciona o filme à lista
    @PostMapping("/cadastrarFilme")
    public String recebeCadastro(@ModelAttribute Filme filme) {
        
        listaFilmes.add(filme);
        return "redirect:/filmes";
}
    
    // Busca o filme pelo ID e disponibiliza seus dados e análises para a página de detalhes
    @GetMapping("/detalhesFilme/{id}")
    public String detalhesFilme(@PathVariable int id, Model model) {

    Filme filmeEncontrado = null;

    for (Filme filme : listaFilmes) {
        if (filme.getId() == id) {
            filmeEncontrado = filme;
            break;
        }
    }

    model.addAttribute("filme", filmeEncontrado);
    Analise novaAnalise = new Analise();
    novaAnalise.setFilme(filmeEncontrado.getTitulo());
    model.addAttribute("analise", novaAnalise);
    model.addAttribute("listaAnalises", listaAnalises);

    return "detalhesFilme";
}
    
    // Recebe uma nova análise, armazena na lista e redireciona para os detalhes do filme
    @PostMapping("/adicionarAnalise")
    public String adicionarAnalise(@ModelAttribute Analise analise) {
        
        listaAnalises.add(analise);
    
        int id = buscarIdFilme(analise.getFilme());
        
        return "redirect:/detalhesFilme/" + id;
}
    
    // Localiza o ID do filme a partir do título informado
    private int buscarIdFilme(String titulo) {
    for (Filme filme : listaFilmes) {
        if (filme.getTitulo().equals(titulo)) {
            return filme.getId();
        }
    }
    return -1;
}
    
}
