package com.mycompany.marketplace.estructuras.avanzadas;

import com.mycompany.marketplace.nodos.NodoHashUsuario;
import com.mycompany.marketplace.model.Usuario;

public class TablaHashUsuarios {

    private NodoHashUsuario[] tabla;
    private int tamanio;

    public TablaHashUsuarios(int tamanio) {
        this.tamanio = tamanio;
        tabla = new NodoHashUsuario[tamanio];
    }

    private int hash(String clave) {
        return Math.abs(clave.hashCode()) % tamanio;
    }

    public void insertar(Usuario u) {

        int i = hash(u.getCorreo());

        NodoHashUsuario nuevo = new NodoHashUsuario(u);

        if (tabla[i] == null) {
            tabla[i] = nuevo;
        } else {
            NodoHashUsuario actual = tabla[i];

            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }

            actual.siguiente = nuevo;
        }
    }

    public Usuario buscar(String correo) {

        int i = hash(correo);

        NodoHashUsuario actual = tabla[i];

        while (actual != null) {
            if (actual.usuario.getCorreo().equals(correo)) {
                return actual.usuario;
            }
            actual = actual.siguiente;
        }

        return null;
    }

    public boolean eliminar(String correo) {

        int i = hash(correo);

        NodoHashUsuario actual = tabla[i];
        NodoHashUsuario anterior = null;

        while (actual != null) {

            if (actual.usuario.getCorreo().equals(correo)) {

                if (anterior == null) {
                    tabla[i] = actual.siguiente;
                } else {
                    anterior.siguiente = actual.siguiente;
                }

                return true;
            }

            anterior = actual;
            actual = actual.siguiente;
        }

        return false;
    }

    public void mostrar() {

        for (int i = 0; i < tamanio; i++) {

            System.out.print("[" + i + "] -> ");

            NodoHashUsuario actual = tabla[i];

            while (actual != null) {
                System.out.print(actual.usuario + " -> ");
                actual = actual.siguiente;
            }

            System.out.println("null");
        }
    }
}