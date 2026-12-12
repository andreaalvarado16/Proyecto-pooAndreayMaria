package edu.ucab.app.console;

import edu.ucab.app.exception.NegocioException;
import edu.ucab.app.model.Cliente;
import edu.ucab.app.model.ItemPedido;
import edu.ucab.app.model.Pedido;
import edu.ucab.app.service.ClienteService;
import edu.ucab.app.service.PedidoService;
import edu.ucab.app.service.ProductoService;

import java.util.List;
import java.util.Scanner;

public class Consola {
    private final Scanner in = new Scanner(System.in);
    private final ClienteService clientes;
    private final ProductoService productos;
    private final PedidoService pedidos;

    public Consola(ClienteService clientes, ProductoService productos, PedidoService pedidos) {
        this.clientes = clientes;
        this.productos = productos;
        this.pedidos = pedidos;
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== SISTEMA DE PEDIDOS ===");
            System.out.println("1. Clientes\n2. Productos\n3. Pedidos\n4. Consultas\n5. Salir");
            String op = leer("Opcion: ");
            if (op.equals("1")) {
                menuClientes();
            } else if (op.equals("2")) {
                menuProductos();
            } else if (op.equals("3")) {
                menuPedidos();
            } else if (op.equals("4")) {
                menuConsultas();
            } else if (op.equals("5")) {
                salir = true;
            } else {
                System.out.println("Opcion invalida.");
            }
        }
        System.out.println("Hasta pronto.");
    }

    private String leer(String mensaje) {
        System.out.print(mensaje);
        return in.nextLine();
    }

    private void menuClientes() {
        System.out.println("\n-- Clientes --\n1. Registrar\n2. Listar\n0. Volver");
        String op = leer("Opcion: ");
        try {
            if (op.equals("1")) {
                String id = leer("Id: ");
                String nombre = leer("Nombre: ");
                Cliente c = clientes.registrar(id, nombre);
                System.out.println("Cliente registrado: " + c);
            } else if (op.equals("2")) {
                imprimir(clientes.listar());
            }
        } catch (NegocioException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void menuProductos() {
        System.out.println("\n-- Productos --\n1. Registrar\n2. Listar\n0. Volver");
        String op = leer("Opcion: ");
        try {
            if (op.equals("1")) {
                String id = leer("Id: ");
                String desc = leer("Descripcion: ");
                double precio = Double.parseDouble(leer("Precio: "));
                System.out.println("Producto registrado: " + productos.registrar(id, desc, precio));
            } else if (op.equals("2")) {
                imprimir(productos.listar());
            }
        } catch (NegocioException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: el precio debe ser un numero.");
        }
    }

    private void menuPedidos() {
        System.out.println("\n-- Pedidos --");
        System.out.println("1. Crear\n2. Agregar producto\n3. Eliminar producto\n4. Seleccionar modalidad");
        System.out.println("5. Confirmar\n6. Procesar\n7. Cancelar\n0. Volver");
        String op = leer("Opcion: ");
        try {
            if (op.equals("1")) {
                Pedido p = pedidos.crear(leer("Id cliente: "));
                System.out.println("Pedido creado: " + p.getId());
            } else if (op.equals("2")) {
                String pid = leer("Id pedido: ");
                String prid = leer("Id producto: ");
                int cantidad = Integer.parseInt(leer("Cantidad: "));
                pedidos.agregarProducto(pid, prid, cantidad);
                System.out.println("Producto agregado.");
            } else if (op.equals("3")) {
                String pid = leer("Id pedido: ");
                String prid = leer("Id producto: ");
                pedidos.eliminarProducto(pid, prid);
                System.out.println("Producto eliminado.");
            } else if (op.equals("4")) {
                System.out.println("Modalidades (escribir en MAYUSCULAS): " + pedidos.listarModalidades());
                String pid = leer("Id pedido: ");
                String modalidad = leer("Modalidad: ");
                pedidos.seleccionarModalidad(pid, modalidad);
                System.out.println("Modalidad seleccionada.");
            } else if (op.equals("5")) {
                pedidos.confirmar(leer("Id pedido: "));
                System.out.println("Pedido confirmado.");
            } else if (op.equals("6")) {
                pedidos.procesar(leer("Id pedido: "));
                System.out.println("Pedido procesado.");
            } else if (op.equals("7")) {
                pedidos.cancelar(leer("Id pedido: "));
                System.out.println("Pedido cancelado.");
            }
        } catch (NegocioException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: la cantidad debe ser un numero entero.");
        }
    }

    private void menuConsultas() {
        System.out.println("\n-- Consultas --\n1. Pedido por id\n2. Todos los pedidos");
        System.out.println("3. Pedidos de un cliente\n4. Pedidos por estado\n0. Volver");
        String op = leer("Opcion: ");
        try {
            if (op.equals("1")) {
                mostrar(pedidos.buscar(leer("Id pedido: ")));
            } else if (op.equals("2")) {
                mostrarLista(pedidos.listar());
            } else if (op.equals("3")) {
                mostrarLista(pedidos.listarPorCliente(leer("Id cliente: ")));
            } else if (op.equals("4")) {
                String estado = leer("Estado (en MAYUSCULAS: CREADO, CONFIRMADO, PROCESADO, CANCELADO): ");
                mostrarLista(pedidos.listarPorEstado(estado));
            }
        } catch (NegocioException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void imprimir(List lista) {
        if (lista.isEmpty()) {
            System.out.println("(sin registros)");
        }
        for (Object o : lista) {
            System.out.println(" - " + o);
        }
    }

    private void mostrarLista(List<Pedido> lista) {
        if (lista.isEmpty()) {
            System.out.println("(sin pedidos)");
        }
        for (Pedido p : lista) {
            mostrar(p);
        }
    }

    private void mostrar(Pedido p) {
        String entrega = "sin seleccionar";
        if (p.getModalidad() != null) {
            entrega = p.getModalidad().getNombre();
        }
        System.out.println("Pedido " + p.getId() + " | Cliente: " + p.getCliente()
                + " | Estado: " + p.getEstado() + " | Entrega: " + entrega);
        for (ItemPedido item : p.getItems()) {
            System.out.println("    " + item);
        }
        System.out.println("    Subtotal: " + p.calcularSubtotal() + " | Entrega: " + p.calcularCostoEntrega()
                + " | TOTAL: " + p.calcularTotal());
    }
}
