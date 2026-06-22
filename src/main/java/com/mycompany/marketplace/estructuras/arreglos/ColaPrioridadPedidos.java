package com.mycompany.marketplace.estructuras.arreglos;

import com.mycompany.marketplace.model.Pedido;

public class ColaPrioridadPedidos {

    private Pedido[] heap;
    private int size;

    public ColaPrioridadPedidos(int capacidad) {
        heap = new Pedido[capacidad];
        size = 0;
    }

    public boolean estaVacia() {
        return size == 0;
    }

    public boolean insertar(Pedido p) {

        if (size == heap.length) return false;

        heap[size] = p;
        subir(size);
        size++;

        return true;
    }

    private void subir(int i) {

        while (i > 0) {
            int padre = (i - 1) / 2;

            if (heap[i].getPrioridad() <= heap[padre].getPrioridad())
                break;

            Pedido temp = heap[i];
            heap[i] = heap[padre];
            heap[padre] = temp;

            i = padre;
        }
    }

    public Pedido extraerMax() {

        if (estaVacia()) return null;

        Pedido raiz = heap[0];

        heap[0] = heap[size - 1];
        size--;

        bajar(0);

        return raiz;
    }

    private void bajar(int i) {

        while (true) {

            int izq = 2 * i + 1;
            int der = 2 * i + 2;
            int mayor = i;

            if (izq < size &&
                heap[izq].getPrioridad() > heap[mayor].getPrioridad()) {
                mayor = izq;
            }

            if (der < size &&
                heap[der].getPrioridad() > heap[mayor].getPrioridad()) {
                mayor = der;
            }

            if (mayor == i) break;

            Pedido temp = heap[i];
            heap[i] = heap[mayor];
            heap[mayor] = temp;

            i = mayor;
        }
    }

    public Pedido peek() {
        if (estaVacia()) return null;

        return heap[0];
    }

    public void mostrar() {
        for (int i = 0; i < size; i++) {
            System.out.println(heap[i]);
        }
    }
}