package com.mycompany.marketplace.nodos;

public class NodoGrafoProducto {

    public String producto;
    public NodoAdyacente cabeza;

    public NodoGrafoProducto(String producto) {
        this.producto = producto;
    }

    public void agregarAdyacente(String nombre) {

        NodoAdyacente nuevo = new NodoAdyacente(nombre);

        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }

        NodoAdyacente actual = cabeza;

        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }

        actual.siguiente = nuevo;
    }

    public void mostrarAdyacentes() {

        NodoAdyacente actual = cabeza;

        while (actual != null) {
            System.out.println("- " + actual.nombre);
            actual = actual.siguiente;
        }
    }
}