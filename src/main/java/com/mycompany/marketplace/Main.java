package com.mycompany.marketplace;

import com.mycompany.marketplace.core.Marketplace;
import com.mycompany.marketplace.model.Vendedor;
import com.mycompany.marketplace.model.Producto;
import com.mycompany.marketplace.model.Pedido;
import com.mycompany.marketplace.model.Usuario;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Marketplace mp = new Marketplace();
        Scanner sc = new Scanner(System.in);

        int op;

        do {

            System.out.println("\n===== MARKETPLACE =====");
            System.out.println("1. Agregar producto");
            System.out.println("2. Eliminar producto");
            System.out.println("3. Ver productos");

            System.out.println("4. Agregar usuario");
            System.out.println("5. Eliminar usuario");
            System.out.println("6. Ver usuarios");

            System.out.println("7. Agregar vendedor");
            System.out.println("8. Siguiente vendedor");

            System.out.println("9. Agregar pedido");
            System.out.println("10. Atender pedido");

            System.out.println("11. Agregar pedido VIP");
            System.out.println("12. Atender pedido VIP");

            System.out.println("13. Ver último producto visto");

            System.out.println("14. Agregar relación (grafo)");
            System.out.println("15. Ver recomendaciones");

            System.out.println("16. Ver productos ordenados por precio");

            System.out.println("0. Salir");

            op = sc.nextInt();

            switch (op) {

                case 1:
                    System.out.print("ID: ");
                    int idp = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nombre: ");
                    String np = sc.nextLine();

                    System.out.print("Precio: ");
                    double pr = sc.nextDouble();

                    mp.agregarProducto(new Producto(idp, np, pr));
                    break;

                case 2:
                    System.out.print("ID a eliminar: ");
                    mp.eliminarProducto(sc.nextInt());
                    break;

                case 3:
                    mp.verProductos();
                    break;

                case 4:
                    System.out.print("ID: ");
                    int iu = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nombre: ");
                    String nu = sc.nextLine();

                    System.out.print("Correo: ");
                    String cu = sc.nextLine();

                    mp.agregarUsuario(new Usuario(iu, nu, cu));
                    break;

                case 5:
                    System.out.print("Correo: ");
                    mp.eliminarUsuario(sc.next());
                    break;

                case 6:
                    mp.verUsuarios();
                    break;

                case 7:
                    System.out.print("ID: ");
                    int iv = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nombre: ");
                    String nv = sc.nextLine();

                    System.out.print("Correo: ");
                    String cv = sc.nextLine();

                    mp.agregarVendedor(new Vendedor(iv, nv, cv));
                    break;

                case 8:
                    System.out.println(mp.siguienteVendedor());
                    break;

                case 9:
                    System.out.print("ID pedido: ");
                    int ip = sc.nextInt();

                    System.out.print("ID producto: ");
                    int ipro = sc.nextInt();

                    System.out.print("Prioridad: ");
                    int prio = sc.nextInt();

                    Producto prod = new Producto(ipro, "Temp", 0);

                    mp.agregarPedido(new Pedido(ip, prod, prio));
                    break;

                case 10:
                    System.out.println(mp.atenderPedido());
                    break;

                case 11:
                    System.out.print("ID pedido VIP: ");
                    int ipv = sc.nextInt();

                    System.out.print("Prioridad: ");
                    int pv = sc.nextInt();

                    mp.agregarPedidoVip(
                        new Pedido(ipv, new Producto(0, "VIP", 0), pv)
                    );
                    break;

                case 12:
                    System.out.println(mp.atenderPedidoVip());
                    break;

                case 13:
                    System.out.println(mp.ultimoVisto());
                    break;

                case 14:
                    sc.nextLine();

                    System.out.print("Producto origen: ");
                    String a = sc.nextLine();

                    System.out.print("Producto destino: ");
                    String b = sc.nextLine();

                    mp.agregarRelacion(a, b);
                    break;

                case 15:
                    sc.nextLine();

                    System.out.print("Producto: ");
                    mp.mostrarRecomendaciones(sc.nextLine());
                    break;

                case 16:
                    mp.mostrarOrdenadoPorPrecio();
                    break;
            }

        } while (op != 0);
    }
}