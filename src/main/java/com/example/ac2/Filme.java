package com.example.ac2;

public class Filme {
    private String id;
    private String nome;
    private String diretor;
    private Integer ano;
    private Integer nota;
    private String genero;
    private Boolean check;


    public Filme() {}

    public Filme(String id, String nome, String diretor, Integer ano, Integer nota, String genero, Boolean check) {
        this.id = id;
        this.nome = nome;
        this.diretor = diretor;
        this.ano = ano;
        this.nota = nota;
        this.genero = genero;
        this.check = check;

    }

    public void setId(String id) {
        this.id = id;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }
    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setCheck(Boolean check) {
        this.check = check;
    }

    public String getNome() {
        return nome;
    }

    public String getId() {
        return id;
    }

    public String getDiretor() {
        return diretor;
    }

    public Integer getAno() {
        return ano;
    }

    public Integer getNota() {
        return nota;
    }

    public Boolean getCheck() {
        return check;
    }

    public String getGenero() {
        return genero;
    }
}
