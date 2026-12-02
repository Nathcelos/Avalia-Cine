
package com.nathalia.AvaliaCine.model;

import org.springframework.stereotype.Component;

/**
 * Representa uma análise de um filme cadastrada no sistema AvaliaCine,
 * armazenando o texto da avaliação e a nota atribuída.
 */
@Component
public class Analise {
    
    // Atributos que armazenam os dados da análise
    private int id;
    private String filme;
    private String analise;
    private Double nota;
    
    // Métodos de acesso e alteração dos atributos
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    
    public String getFilme() {return filme;}
    public void setFilme(String filme) {this.filme = filme;}
    
    public String getAnalise() {return analise;}
    public void setAnalise(String analise) {this.analise = analise;}
    
    public Double getNota() {return nota;}
    public void setNota(Double nota) {this.nota = nota;}
    
    
}
