package com.mycompany.marketplace.estructuras.lineales;

import com.mycompany.marketplace.nodos.NodoDoble;
import com.mycompany.marketplace.model.Pedido;

public class ListaDoblePedidos {

    private NodoDoble cabeza;
    private NodoDoble cola;

    public void insertar(Pedido p) {

        NodoDoble nuevo = new NodoDoble(p);

        if (cabeza == null) {
            cabeza = cola = nuevo;
            return;
        }

        cola.siguiente = nuevo;
        nuevo.anterior = cola;
        cola = nuevo;
    }

    public boolean eliminar(int id) {

        NodoDoble actual = cabeza;

        while (actual != null &&
               actual.dato.getId() != id) {
            actual = actual.siguiente;
        }

        if (actual == null) return false;

        if (actual == cabeza) {
            cabeza = cabeza.siguiente;
            if (cabeza != null)
                cabeza.anterior = null;
        }

        else if (actual == cola) {
            cola = cola.anterior;
            cola.siguiente = null;
        }

        else {
            actual.anterior.siguiente = actual.siguiente;
            actual.siguiente.anterior = actual.anterior;
        }

        return true;
    }

    public void mostrar() {

        NodoDoble actual = cabeza;

        while (actual != null) {
            System.out.println(actual.dato);
            actual = actual.siguiente;
        }
    }
}