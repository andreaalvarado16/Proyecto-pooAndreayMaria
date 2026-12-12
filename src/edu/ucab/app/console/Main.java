package edu.ucab.app.console;

import edu.ucab.app.model.Cliente;
import edu.ucab.app.model.Pedido;
import edu.ucab.app.model.Producto;
import edu.ucab.app.repository.RepositorioMemoria;
import edu.ucab.app.service.ClienteService;
import edu.ucab.app.service.PedidoService;
import edu.ucab.app.service.ProductoService;

public class Main {
    public static void main(String[] args) {
        ClienteService clientes = new ClienteService(new RepositorioMemoria<Cliente>());
        ProductoService productos = new ProductoService(new RepositorioMemoria<Producto>());
        PedidoService pedidos = new PedidoService(new RepositorioMemoria<Pedido>(), clientes, productos);
        new Consola(clientes, productos, pedidos).iniciar();
    }
}
