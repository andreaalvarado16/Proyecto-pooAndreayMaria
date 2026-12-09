package edu.ucab.app.model;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.OperacionNoPermitidaException;
import edu.ucab.app.exception.PedidoVacioException;
import edu.ucab.app.exception.ProductoNoEncontradoException;
import edu.ucab.app.exception.ProductoRepetidoException;
import edu.ucab.app.model.entrega.EstrategiaEntrega;

import java.util.ArrayList;
import java.util.List;

public class Pedido extends Entidad {
    private final Cliente cliente;
    private final List<ItemPedido> items = new ArrayList<ItemPedido>();
    private String estado = EstadoPedido.CREADO;
    private EstrategiaEntrega modalidad;

    public Pedido(String id, Cliente cliente) {
        super(id);
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getEstado() {
        return estado;
    }

    public EstrategiaEntrega getModalidad() {
        return modalidad;
    }

    public List<ItemPedido> getItems() {
        return new ArrayList<ItemPedido>(items);
    }

    private ItemPedido buscarItem(String productoId) {
        for (ItemPedido item : items) {
            if (item.getProducto().getId().equals(productoId)) {
                return item;
            }
        }
        return null;
    }

    private void verificarModificable() throws OperacionNoPermitidaException {
        if (!estado.equals(EstadoPedido.CREADO)) {
            throw new OperacionNoPermitidaException(
                    "El pedido " + getId() + " esta " + estado + " y no admite modificaciones.");
        }
    }

    public void agregarProducto(Producto producto, int cantidad)
            throws OperacionNoPermitidaException, ProductoRepetidoException, DatoInvalidoException {
        verificarModificable();
        if (buscarItem(producto.getId()) != null) {
            throw new ProductoRepetidoException(
                    "El producto " + producto.getId() + " ya esta en el pedido " + getId() + ".");
        }
        items.add(new ItemPedido(producto, cantidad));
    }

    public void eliminarProducto(String productoId)
            throws OperacionNoPermitidaException, ProductoNoEncontradoException {
        verificarModificable();
        ItemPedido item = buscarItem(productoId);
        if (item == null) {
            throw new ProductoNoEncontradoException(
                    "El producto " + productoId + " no esta en el pedido " + getId() + ".");
        }
        items.remove(item);
    }

    public void setModalidad(EstrategiaEntrega modalidad) throws OperacionNoPermitidaException {
        verificarModificable();
        this.modalidad = modalidad;
    }

    public double calcularSubtotal() {
        double suma = 0;
        for (ItemPedido item : items) {
            suma += item.subtotal();
        }
        return suma;
    }

    public double calcularCostoEntrega() {
        if (modalidad == null) {
            return 0;
        }
        return modalidad.calcularCosto(calcularSubtotal());
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularCostoEntrega();
    }

    public void confirmar() throws OperacionNoPermitidaException, PedidoVacioException {
        if (!estado.equals(EstadoPedido.CREADO)) {
            throw new OperacionNoPermitidaException(
                    "No se puede confirmar un pedido en estado " + estado + ".");
        }
        if (items.isEmpty()) {
            throw new PedidoVacioException("No se puede confirmar un pedido vacio.");
        }
        if (modalidad == null) {
            throw new OperacionNoPermitidaException(
                    "Debe seleccionar una modalidad de entrega antes de confirmar.");
        }
        estado = EstadoPedido.CONFIRMADO;
    }

    public void procesar() throws OperacionNoPermitidaException {
        if (!estado.equals(EstadoPedido.CONFIRMADO)) {
            throw new OperacionNoPermitidaException(
                    "Solo un pedido CONFIRMADO puede procesarse (estado actual: " + estado + ").");
        }
        estado = EstadoPedido.PROCESADO;
    }

    public void cancelar() throws OperacionNoPermitidaException {
        if (!estado.equals(EstadoPedido.CREADO)) {
            throw new OperacionNoPermitidaException(
                    "Solo un pedido CREADO puede cancelarse (estado actual: " + estado + ").");
        }
        estado = EstadoPedido.CANCELADO;
    }
}
