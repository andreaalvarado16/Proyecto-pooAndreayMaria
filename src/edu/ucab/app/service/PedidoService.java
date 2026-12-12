package edu.ucab.app.service;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.NegocioException;
import edu.ucab.app.exception.PedidoNoEncontradoException;
import edu.ucab.app.model.Cliente;
import edu.ucab.app.model.EstadoPedido;
import edu.ucab.app.model.Pedido;
import edu.ucab.app.model.Producto;
import edu.ucab.app.model.entrega.EntregaEstandar;
import edu.ucab.app.model.entrega.EntregaExpress;
import edu.ucab.app.model.entrega.EstrategiaEntrega;
import edu.ucab.app.model.entrega.RetiroEnEstablecimiento;
import edu.ucab.app.repository.Repositorio;

import java.util.ArrayList;
import java.util.List;

public class PedidoService {
    private final Repositorio<Pedido> pedidos;
    private final ClienteService clientes;
    private final ProductoService productos;
    private final List<EstrategiaEntrega> modalidades = new ArrayList<EstrategiaEntrega>();
    private int contador = 0;

    public PedidoService(Repositorio<Pedido> pedidos, ClienteService clientes, ProductoService productos) {
        this.pedidos = pedidos;
        this.clientes = clientes;
        this.productos = productos;
        registrarModalidad(new RetiroEnEstablecimiento());
        registrarModalidad(new EntregaEstandar());
        registrarModalidad(new EntregaExpress());
    }

    public void registrarModalidad(EstrategiaEntrega modalidad) {
        modalidades.add(modalidad);
    }

    public List<String> listarModalidades() {
        List<String> nombres = new ArrayList<String>();
        for (EstrategiaEntrega m : modalidades) {
            nombres.add(m.getNombre());
        }
        return nombres;
    }

    private EstrategiaEntrega buscarModalidad(String nombre) {
        for (EstrategiaEntrega m : modalidades) {
            if (m.getNombre().equals(nombre)) {
                return m;
            }
        }
        return null;
    }

    public Pedido crear(String clienteId) throws NegocioException {
        Cliente cliente = clientes.buscar(clienteId);
        contador++;
        Pedido pedido = new Pedido("PED-" + contador, cliente);
        pedidos.guardar(pedido);
        return pedido;
    }

    public void agregarProducto(String pedidoId, String productoId, int cantidad) throws NegocioException {
        Pedido pedido = buscar(pedidoId);
        Producto producto = productos.buscar(productoId);
        pedido.agregarProducto(producto, cantidad);
    }

    public void eliminarProducto(String pedidoId, String productoId) throws NegocioException {
        buscar(pedidoId).eliminarProducto(productoId);
    }

    public void seleccionarModalidad(String pedidoId, String nombreModalidad) throws NegocioException {
        Pedido pedido = buscar(pedidoId);
        EstrategiaEntrega modalidad = buscarModalidad(nombreModalidad);
        if (modalidad == null) {
            throw new DatoInvalidoException("Modalidad de entrega no reconocida: " + nombreModalidad);
        }
        pedido.setModalidad(modalidad);
    }

    public void confirmar(String pedidoId) throws NegocioException {
        buscar(pedidoId).confirmar();
    }

    public void procesar(String pedidoId) throws NegocioException {
        buscar(pedidoId).procesar();
    }

    public void cancelar(String pedidoId) throws NegocioException {
        buscar(pedidoId).cancelar();
    }

    public double subtotal(String pedidoId) throws PedidoNoEncontradoException {
        return buscar(pedidoId).calcularSubtotal();
    }

    public double total(String pedidoId) throws PedidoNoEncontradoException {
        return buscar(pedidoId).calcularTotal();
    }

    public Pedido buscar(String pedidoId) throws PedidoNoEncontradoException {
        Pedido pedido = pedidos.buscarPorId(pedidoId);
        if (pedido == null) {
            throw new PedidoNoEncontradoException("No existe el pedido " + pedidoId + ".");
        }
        return pedido;
    }

    public List<Pedido> listar() {
        return pedidos.listar();
    }

    public List<Pedido> listarPorCliente(String clienteId) {
        List<Pedido> resultado = new ArrayList<Pedido>();
        for (Pedido p : pedidos.listar()) {
            if (p.getCliente().getId().equals(clienteId)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public List<Pedido> listarPorEstado(String estado) throws DatoInvalidoException {
        if (!EstadoPedido.esValido(estado)) {
            throw new DatoInvalidoException("Estado no valido: " + estado);
        }
        List<Pedido> resultado = new ArrayList<Pedido>();
        for (Pedido p : pedidos.listar()) {
            if (p.getEstado().equals(estado)) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}
