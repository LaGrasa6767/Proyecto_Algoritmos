package com.mycompany.marketplace.estructuras.lineales;

import com.mycompany.marketplace.nodos.NodoSimple;
import com.mycompany.marketplace.model.Producto;

public class ListaSimpleProductos {

    private NodoSimple cabeza;

    public void insertar(Producto p) {
        NodoSimple nuevo = new NodoSimple(p);

        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }

        NodoSimple actual = cabeza;

        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }

        actual.siguiente = nuevo;
    }

    public boolean eliminar(int id) {
        if (cabeza == null) return false;

        if (cabeza.dato.getId() == id) {
            cabeza = cabeza.siguiente;
            return true;
        }

        NodoSimple actual = cabeza;

        while (actual.siguiente != null &&
               actual.siguiente.dato.getId() != id) {
            actual = actual.siguiente;
        }

        if (actual.siguiente == null) return false;

        actual.siguiente = actual.siguiente.siguiente;
        return true;
    }

    public Producto buscar(int id) {
        NodoSimple actual = cabeza;

        while (actual != null) {
            if (actual.dato.getId() == id)
                return actual.dato;

            actual = actual.siguiente;
        }

        return null;
    }

    public void mostrar() {
        NodoSimple actual = cabeza;

        while (actual != null) {
            System.out.println(actual.dato);
            actual = actual.siguiente;
        }
    }
}