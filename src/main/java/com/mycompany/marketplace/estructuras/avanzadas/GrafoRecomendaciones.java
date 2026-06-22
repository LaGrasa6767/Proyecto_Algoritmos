package com.mycompany.marketplace.estructuras.avanzadas;

import com.mycompany.marketplace.nodos.NodoGrafoProducto;
import java.util.*;

public class GrafoRecomendaciones {

    private NodoGrafoProducto[] nodos;
    private int tamanio;

    public GrafoRecomendaciones(int tamanio) {
        this.tamanio = tamanio;
        nodos = new NodoGrafoProducto[tamanio];
    }

    private int hash(String clave) {
        return Math.abs(clave.hashCode()) % tamanio;
    }

    public void agregarRelacion(String origen, String destino) {

        int i = hash(origen);

        if (nodos[i] == null) {
            nodos[i] = new NodoGrafoProducto(origen);
        }

        nodos[i].agregarAdyacente(destino);
    }

    public void mostrar(String producto) {

        int i = hash(producto);

        if (nodos[i] == null) {
            System.out.println("Sin recomendaciones");
            return;
        }

        System.out.println("Recomendaciones de " + producto + ":");

        nodos[i].mostrarAdyacentes();
    }
}