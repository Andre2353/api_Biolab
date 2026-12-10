package com.biolab.copa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "selecoes")
public class Selecao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String uniforme;

    @Column(nullable = false, length = 100)
    private String mascote;

    public Selecao() {
    }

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
