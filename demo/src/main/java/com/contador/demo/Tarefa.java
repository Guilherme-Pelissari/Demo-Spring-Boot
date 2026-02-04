package com.contador.demo;

public class Tarefa {
    private String descricao;
    private boolean concluida;
    private String pessoaResponsavel;

    public Tarefa(){}

    public Tarefa(String descricao, String pessoaResponsavel, boolean concluida) {
        this.descricao = descricao;
        this.pessoaResponsavel = pessoaResponsavel;
        this.concluida = concluida;
    }

    public String getDescricao() {
        return descricao;
    }


    public String getPessoaResponsavel() {
        return pessoaResponsavel;
    }


    public boolean isConcluida() {
        return concluida;
    }

    @Override
    public String toString() {
        return "Tarefa{" +
                "descricao='" + descricao + '\'' +
                ", concluida=" + concluida +
                ", pessoaResponsavel='" + pessoaResponsavel + '\'' +
                '}';
    }
}
