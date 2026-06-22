package com.mycompany.marketplace.nodos;

import com.mycompany.marketplace.model.Usuario;

public class NodoUsuario {

   public Usuario dato;
    public    NodoUsuario siguiente;

    public NodoUsuario(Usuario dato) {
        this.dato = dato;
    }
}