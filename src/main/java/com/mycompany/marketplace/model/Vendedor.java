package com.mycompany.marketplace.model;

public class Vendedor extends Usuario {

    public Vendedor(int id, String nombre, String correo) {
        super(id, nombre, correo);
    }

    public void publicarProducto() {
        System.out.println(nombre + " publicó un producto.");
    }
}