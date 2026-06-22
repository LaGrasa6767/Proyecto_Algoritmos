package com.mycompany.marketplace.nodos;

import com.mycompany.marketplace.model.Usuario;

public class NodoHashUsuario {

    public Usuario usuario;
    public NodoHashUsuario siguiente;

    public NodoHashUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}