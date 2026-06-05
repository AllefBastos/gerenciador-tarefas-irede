package com.todolist.todolistjfx.model;

public class TaskManager {

    private Long id;
    private String titulo;
    private String descricao;
    private boolean concluido;

    public TaskManager() {
    }

    public TaskManager(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluido = false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isConcluido() {
        return concluido;
    }

    public void setConcluido(boolean concluido) {
        this.concluido = concluido;
    }
}
