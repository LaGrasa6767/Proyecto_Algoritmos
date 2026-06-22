package com.mycompany.marketplace.estructuras.arreglos;

import com.mycompany.marketplace.model.Pedido;

public class ColaPedidos {

    private Pedido[] datos;
    private int frente;
    private int fin;
    private int cantidad;

    public ColaPedidos(int capacidad) {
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

        fin++;
        datos[fin] = p;
        cantidad++;

        return true;
    }

    public Pedido dequeue() {
        if (estaVacia()) return null;

        Pedido p = datos[frente];

        frente++;
        cantidad--;

        return p;
    }

    public Pedido peek() {
        if (estaVacia()) return null;

        return datos[frente];
    }

    public void mostrar() {
        for (int i = frente; i <= fin; i++) {
            System.out.println(datos[i]);
        }
    }
}