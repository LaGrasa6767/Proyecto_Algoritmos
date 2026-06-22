package com.mycompany.marketplace.nodos;

import com.mycompany.marketplace.model.Pedido;

public class NodoDoble {

    public Pedido dato;

    public NodoDoble siguiente;
    public NodoDoble anterior;

    public NodoDoble(Pedido dato) {
        this.dato = dato;
    }
}