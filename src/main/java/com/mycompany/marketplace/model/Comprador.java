package com.mycompany.marketplace.model;

public class Comprador extends Usuario {

    public Comprador(int id, String nombre, String correo) {
        super(id, nombre, correo);
    }

    public void comprarProducto() {
        System.out.println(nombre + " realizó una compra.");
    }
}