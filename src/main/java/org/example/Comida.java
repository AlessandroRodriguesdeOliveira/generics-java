package org.example;

public class Comida implements IItensInventario{
    private String nome;
    private Integer valor;

    public Comida(String nome, Integer valor) {
        this.valor = valor;
        this.nome = nome;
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
