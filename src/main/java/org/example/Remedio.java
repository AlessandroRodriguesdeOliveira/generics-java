package org.example;

public class Remedio implements IItensInventario{
    private String nome;
    private Integer valor;

    public Remedio(String nome, Integer valor) {
        this.nome = nome;
        this.valor = valor;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public Integer getValor() {
        return valor;
    }

}
