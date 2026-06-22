package com.mycompany.marketplace.estructuras.lineales;

import com.mycompany.marketplace.nodos.NodoUsuario;
import com.mycompany.marketplace.model.Usuario;

public class ListaCircularUsuarios {

    private NodoUsuario cabeza;
    private NodoUsuario cola;

    public void insertar(Usuario u) {

        NodoUsuario nuevo = new NodoUsuario(u);

        if (cabeza == null) {
            cabeza = cola = nuevo;
            cola.siguiente = cabeza;
            return;
        }

        cola.siguiente = nuevo;
        cola = nuevo;
        cola.siguiente = cabeza;
    }

    public boolean eliminar(String correo) {

        if (cabeza == null) return false;

        NodoUsuario actual = cabeza;
        NodoUsuario anterior = cola;

        do {
            if (actual.dato.getCorreo().equals(correo)) {

                if (actual == cabeza) {
                    cabeza = cabeza.siguiente;
                    cola.siguiente = cabeza;
                }

                else if (actual == cola) {
                    cola = anterior;
                    cola.siguiente = cabeza;
                }

                else {
                    anterior.siguiente = actual.siguiente;
                }

                return true;
            }

            anterior = actual;
            actual = actual.siguiente;

        } while (actual != cabeza);

        return false;
    }

    public void mostrar() {

        if (cabeza == null) return;

        NodoUsuario actual = cabeza;

        do {
            System.out.println(actual.dato);
            actual = actual.siguiente;
        } while (actual != cabeza);
    }
}