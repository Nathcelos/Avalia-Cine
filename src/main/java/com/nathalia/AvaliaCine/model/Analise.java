
package com.nathalia.AvaliaCine.model;

/**
 * Representa uma análise de um filme cadastrada no sistema AvaliaCine,
 * armazenando o texto da avaliação e a nota atribuída.
 */
public class Analise {
    
    // Atributos que armazenam os dados da análise
    int id;
    String filme;
    String analise;
    double nota;
    
    // Métodos de acesso e alteração dos atributos
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    
    public String getFilme() {return filme;}
    public void setFilme(String filme) {this.filme = filme;}
    
    public String getAnalise() {return analise;}
    public void setAnalise(String analise) {this.analise = analise;}
    
    public double getNota() {return nota;}
    public void setNota(double nota) {this.nota = nota;}
    
    
}
