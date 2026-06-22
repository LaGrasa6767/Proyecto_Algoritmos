package com.mycompany.marketplace.estructuras.arreglos;

import com.mycompany.marketplace.model.Pedido;

public class ColaCircularPedidos {

    private Pedido[] datos;
    private int frente;
    private int fin;
    private int cantidad;

    public ColaCircularPedidos(int capacidad) {
        datos = new Pedido[capacidad];
        frente = 0;
        fin = -1;
        cantidad = 0;
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public boolean estaLlena() {
        return cantidad == datos.length;
    }

    public boolean enqueue(Pedido p) {
        if (estaLlena()) return false;

        fin = (fin + 1) % datos.length;
        datos[fin] = p;
        cantidad++;

        return true;
    }

    public Pedido dequeue() {
        if (estaVacia()) return null;

        Pedido p = datos[frente];

        frente = (frente + 1) % datos.length;
        cantidad--;

        return p;
    }

    public Pedido peek() {
        if (estaVacia()) return null;

        return datos[frente];
    }

    public void mostrar() {

        for (int i = 0; i < cantidad; i++) {
            int index = (frente + i) % datos.length;
            System.out.println(datos[index]);
        }
    }
}