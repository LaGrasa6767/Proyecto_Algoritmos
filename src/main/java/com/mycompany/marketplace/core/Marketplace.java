package com.mycompany.marketplace.core;

import com.mycompany.marketplace.estructuras.avanzadas.TablaHashUsuarios;
import com.mycompany.marketplace.estructuras.avanzadas.ArbolProductos;
import com.mycompany.marketplace.estructuras.avanzadas.GrafoRecomendaciones;
import com.mycompany.marketplace.estructuras.arreglos.ColaPedidos;
import com.mycompany.marketplace.estructuras.arreglos.ColaPrioridadPedidos;
import com.mycompany.marketplace.estructuras.arreglos.PilaProductos;
import com.mycompany.marketplace.estructuras.lineales.ListaSimpleProductos;
import com.mycompany.marketplace.estructuras.lineales.ListaDoblePedidos;
import com.mycompany.marketplace.estructuras.lineales.ListaCircularUsuarios;
import com.mycompany.marketplace.estructuras.lineales.ListaCircularDobleVendedores;
import com.mycompany.marketplace.model.Vendedor;
import com.mycompany.marketplace.model.Producto;
import com.mycompany.marketplace.model.Pedido;
import com.mycompany.marketplace.model.Usuario;

public class Marketplace {

    // LISTAS MANUALES
    private ListaSimpleProductos productos = new ListaSimpleProductos();
    private ListaDoblePedidos pedidos = new ListaDoblePedidos();
    private ListaCircularUsuarios usuarios = new ListaCircularUsuarios();
    private ListaCircularDobleVendedores vendedores = new ListaCircularDobleVendedores();

    // ESTRUCTURAS AVANZADAS
    private PilaProductos vistos = new PilaProductos(50);
    private ColaPedidos colaPedidos = new ColaPedidos(50);
    private ColaPrioridadPedidos pedidosVip = new ColaPrioridadPedidos(50);

    private TablaHashUsuarios hashUsuarios = new TablaHashUsuarios(20);
    private ArbolProductos arbolProductos = new ArbolProductos();
    private GrafoRecomendaciones grafo = new GrafoRecomendaciones(20);

    // =========================
    // PRODUCTOS
    // =========================
    public void agregarProducto(Producto p) {
        productos.insertar(p);
        arbolProductos.insertar(p);
    }

    public void eliminarProducto(int id) {
        productos.eliminar(id);
    }

    public void verProductos() {
        productos.mostrar();
    }

    // =========================
    // USUARIOS
    // =========================
    public void agregarUsuario(Usuario u) {
        usuarios.insertar(u);
    }

    public void eliminarUsuario(String correo) {
        usuarios.eliminar(correo);
    }

    public void verUsuarios() {
        usuarios.mostrar();
    }

    // =========================
    // VENDEDORES
    // =========================
    public void agregarVendedor(Vendedor v) {
        vendedores.insertar(v);
    }

    public Vendedor siguienteVendedor() {
        return vendedores.siguiente();
    }

    public void eliminarVendedor(String nombre) {
        vendedores.eliminar(nombre);
    }

    // =========================
    // PEDIDOS
    // =========================
    public void agregarPedido(Pedido p) {
        pedidos.insertar(p);
        colaPedidos.enqueue(p);
    }

    public void agregarPedidoVip(Pedido p) {
        pedidosVip.insertar(p);
    }

    public Pedido atenderPedido() {
        return colaPedidos.dequeue();
    }

    public Pedido atenderPedidoVip() {
        return pedidosVip.extraerMax();
    }

    // =========================
    // VISTOS
    // =========================
    public void verProducto(Producto p) {
        vistos.push(p);
    }

    public Producto ultimoVisto() {
        return vistos.peek();
    }

    // =========================
    // RECOMENDACIONES
    // =========================
    public void agregarRelacion(String a, String b) {
        grafo.agregarRelacion(a, b);
    }

    public void mostrarRecomendaciones(String p) {
        grafo.mostrar(p);
    }

    // =========================
    // ARBOL
    // =========================
    public void mostrarOrdenadoPorPrecio() {
        arbolProductos.inOrden();
    }

    // =========================
    // HASH
    // =========================
    public Usuario buscarUsuario(String correo) {
        return hashUsuarios.buscar(correo);
    }
}