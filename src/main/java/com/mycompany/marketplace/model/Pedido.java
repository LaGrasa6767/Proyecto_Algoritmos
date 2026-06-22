package com.mycompany.marketplace.model;

public class Pedido {

    private int id;
    private Producto producto;
    private int prioridad;

    public Pedido(int id, Producto producto, int prioridad) {
        this.id = id;
        this.producto = producto;
        this.prioridad = prioridad;
    }

    public int getId() {
        return id;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getPrioridad() {
        return prioridad;
    }

    @Override
    public String toString() {
        return "Pedido " + id +
                " -> " + producto.getNombre() +
                " (Prioridad: " + prioridad + ")";
    }
}