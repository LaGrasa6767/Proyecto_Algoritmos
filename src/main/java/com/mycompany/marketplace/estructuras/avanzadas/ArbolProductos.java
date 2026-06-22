package com.mycompany.marketplace.estructuras.avanzadas;

import com.mycompany.marketplace.nodos.NodoArbolProducto;
import com.mycompany.marketplace.model.Producto;

public class ArbolProductos {

    private NodoArbolProducto raiz;

    public void insertar(Producto p) {
        raiz = insertarRec(raiz, p);
    }

    private NodoArbolProducto insertarRec(NodoArbolProducto nodo, Producto p) {

        if (nodo == null) {
            return new NodoArbolProducto(p);
        }

        if (p.getPrecio() < nodo.producto.getPrecio()) {
            nodo.izquierda = insertarRec(nodo.izquierda, p);
        } else {
            nodo.derecha = insertarRec(nodo.derecha, p);
        }

        return nodo;
    }

    public Producto buscar(double precio) {
        return buscarRec(raiz, precio);
    }

    private Producto buscarRec(NodoArbolProducto nodo, double precio) {

        if (nodo == null) return null;

        if (nodo.producto.getPrecio() == precio)
            return nodo.producto;

        if (precio < nodo.producto.getPrecio())
            return buscarRec(nodo.izquierda, precio);

        return buscarRec(nodo.derecha, precio);
    }

    public void inOrden() {
        inOrdenRec(raiz);
    }

    private void inOrdenRec(NodoArbolProducto nodo) {

        if (nodo == null) return;

        inOrdenRec(nodo.izquierda);
        System.out.println(nodo.producto);
        inOrdenRec(nodo.derecha);
    }
}