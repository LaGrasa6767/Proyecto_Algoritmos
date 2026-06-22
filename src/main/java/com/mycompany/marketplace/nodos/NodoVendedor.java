package com.mycompany.marketplace.nodos;

import com.mycompany.marketplace.model.Vendedor;

public class NodoVendedor {

    public Vendedor dato;

    public NodoVendedor siguiente;
    public NodoVendedor anterior;

    public NodoVendedor(Vendedor dato) {
        this.dato = dato;
    }
}