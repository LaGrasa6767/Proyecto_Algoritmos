package com.mycompany.marketplace.estructuras.arreglos;

import com.mycompany.marketplace.model.Producto;

public class PilaProductos {

    private Producto[] datos;
    private int tope;

    public PilaProductos(int capacidad) {
        datos = new Producto[capacidad];
        tope = -1;
    }

    public boolean estaVacia() {
        return tope == -1;
    }

    public boolean estaLlena() {
        return tope == datos.length - 1;
    }

    public boolean push(Producto p) {
        if (estaLlena()) return false;

        datos[++tope] = p;
        return true;
    }

    public Producto pop() {
        if (estaVacia()) return null;

        return datos[tope--];
    }

    public Producto peek() {
        if (estaVacia()) return null;

        return datos[tope];
    }

    public void mostrar() {
        for (int i = tope; i >= 0; i--) {
            System.out.println(datos[i]);
        }
    }
}