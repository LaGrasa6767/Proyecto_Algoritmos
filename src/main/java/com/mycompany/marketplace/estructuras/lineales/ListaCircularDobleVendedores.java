package com.mycompany.marketplace.estructuras.lineales;

import com.mycompany.marketplace.nodos.NodoVendedor;
import com.mycompany.marketplace.model.Vendedor;

public class ListaCircularDobleVendedores {

    private NodoVendedor actual;

    public void insertar(Vendedor v) {

        NodoVendedor nuevo = new NodoVendedor(v);

        if (actual == null) {
            actual = nuevo;
            actual.siguiente = actual;
            actual.anterior = actual;
            return;
        }

        NodoVendedor ultimo = actual.anterior;

        ultimo.siguiente = nuevo;
        nuevo.anterior = ultimo;

        nuevo.siguiente = actual;
        actual.anterior = nuevo;
    }

    public Vendedor siguiente() {

        if (actual == null) return null;

        actual = actual.siguiente;
        return actual.dato;
    }

    public Vendedor anterior() {

        if (actual == null) return null;

        actual = actual.anterior;
        return actual.dato;
    }

    public boolean eliminar(String nombre) {

        if (actual == null) return false;

        NodoVendedor temp = actual;

        do {
            if (temp.dato.getNombre().equals(nombre)) {

                if (temp.siguiente == temp) {
                    actual = null;
                    return true;
                }

                temp.anterior.siguiente = temp.siguiente;
                temp.siguiente.anterior = temp.anterior;

                if (temp == actual)
                    actual = temp.siguiente;

                return true;
            }

            temp = temp.siguiente;

        } while (temp != actual);

        return false;
    }

    public void mostrar() {

        if (actual == null) return;

        NodoVendedor temp = actual;

        do {
            System.out.println(temp.dato);
            temp = temp.siguiente;
        } while (temp != actual);
    }
}