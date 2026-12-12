package edu.ucab.app.service;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.IdDuplicadoException;
import edu.ucab.app.exception.ProductoNoEncontradoException;
import edu.ucab.app.model.Producto;
import edu.ucab.app.repository.Repositorio;

import java.util.List;

public class ProductoService {
    private final Repositorio<Producto> repositorio;

    public ProductoService(Repositorio<Producto> repositorio) {
        this.repositorio = repositorio;
    }

    public Producto registrar(String id, String descripcion, double precio)
            throws DatoInvalidoException, IdDuplicadoException {
        Producto producto = new Producto(id, descripcion, precio);
        repositorio.guardar(producto);
        return producto;
    }

    public Producto buscar(String id) throws ProductoNoEncontradoException {
        Producto producto = repositorio.buscarPorId(id);
        if (producto == null) {
            throw new ProductoNoEncontradoException("No existe el producto " + id + ".");
        }
        return producto;
    }

    public List<Producto> listar() {
        return repositorio.listar();
    }
}
