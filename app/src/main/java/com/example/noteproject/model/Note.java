package com.example.noteproject.model;

public class Note {

    private int id;
    private String titulo;
    private String conteudo;

    // Construtor para criar uma nova anotação
    public Note(String titulo, String conteudo){
        this.titulo = titulo;
        this.conteudo = conteudo;
    }

    // Construtor usado quando vem do banco com ID
    public Note(int id, String titulo, String conteudo){
        this.id = id;
        this.titulo = titulo;
        this.conteudo = conteudo;
    }

    public int getId() {
        return id;
    }
    public String getTitulo() {
        return titulo;
    }
    public String getConteudo() {
        return conteudo;
    }
}
