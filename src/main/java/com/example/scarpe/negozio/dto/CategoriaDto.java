package com.example.scarpe.negozio.dto;

public class CategoriaDto {

    private Integer id_cat; 
    private String nome;

  
    public CategoriaDto() {}


    public Integer getId_cat() { 
        return id_cat; 
    }
    
    public void setId_cat(Integer id_cat) { 
        this.id_cat = id_cat; 
    }

    public String getNome() { 
        return nome; 
    }
    
    public void setNome(String nome) { 
        this.nome = nome; 
    }
}