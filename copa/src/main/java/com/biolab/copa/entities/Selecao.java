package com.biolab.copa.entities;

import jakarta.persistence.*;

@Entity
public class Selecao {
    @Id
    @GeneratedValue
    private Long id;
    private String nome;
    private String uniforme;
    private String mascote;
    public Selecao(){}

    public Selecao(String nome, String uniforme, String mascote) {
        this.nome = nome;
        this.uniforme = uniforme;
        this.mascote = mascote;
    }

    public Selecao(Long id, String nome, String uniforme, String mascote) {
        this.id = id;
        this.nome = nome;
        this.uniforme = uniforme;
        this.mascote = mascote;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getUniforme() {
        return uniforme;
    }

    public void setUniforme(String uniforme) {
        this.uniforme = uniforme;
    }

    public String getMascote() {
        return mascote;
    }

    public void setMascote(String mascote) {
        this.mascote = mascote;
    }
}
