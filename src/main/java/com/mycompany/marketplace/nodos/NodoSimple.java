package com.mycompany.marketplace.nodos;

import com.mycompany.marketplace.model.Producto;

public class NodoSimple {

    public Producto dato;
    public NodoSimple siguiente;

    public NodoSimple(Producto dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}