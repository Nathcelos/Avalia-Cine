
package com.nathalia.AvaliaCine.model;

/**
 * Representa um filme cadastrado no sistema AvaliaCine,
 * armazenando suas principais informações.
 */
public class Filme {
    
    // Identificador único do filme
    private int id;
    
    // Informações descritivas do filme
    private String titulo;
    private String sinopse;
    private String genero;
    private int anoLancamento;
    
    // Métodos de acesso e alteração dos atributos
    public int getId(){return id;}
    public void setId(int id) {this.id = id;}
    
    public String getTitulo() {return titulo;}
    public void setTitulo(String titulo) {this.titulo = titulo;}
            
    public String getSinopse() {return sinopse;}
    public void setSinopse(String sinopse) {this.sinopse = sinopse;}
    
    public String getGenero() {return genero;}
    public void setGenero(String genero) {this.genero = genero;}
    
    public int getAnoLancamento() {return anoLancamento;}
    public void setAnoLancamento(int anoLancamento) {this.anoLancamento = anoLancamento;}
    
}
