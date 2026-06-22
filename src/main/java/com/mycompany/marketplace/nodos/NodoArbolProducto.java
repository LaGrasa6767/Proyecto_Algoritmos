package com.mycompany.marketplace.nodos;

import com.mycompany.marketplace.model.Producto;

public class NodoArbolProducto {

    public Producto producto;

    public NodoArbolProducto izquierda;
    public NodoArbolProducto derecha;

    public NodoArbolProducto(Producto producto) {
        this.producto = producto;
    }
}