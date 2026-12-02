package org.example;

import java.util.ArrayList;

public class Inventario <T extends IItensInventario>{
    private ArrayList<T> lista;

    public Inventario(){
        this.lista = new ArrayList<>();
    }

    public void add(T item){
        lista.add(item);
    }

    public void temIventario(){
        for(T item : lista){
            System.out.println(item.getNome() + " " + item.getValor());
        }
    }


}
