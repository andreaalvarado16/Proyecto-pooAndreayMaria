package edu.ucab.app.service;

import edu.ucab.app.exception.ClienteNoEncontradoException;
import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.IdDuplicadoException;
import edu.ucab.app.model.Cliente;
import edu.ucab.app.repository.Repositorio;

import java.util.List;

public class ClienteService {
    private final Repositorio<Cliente> repositorio;

    public ClienteService(Repositorio<Cliente> repositorio) {
        this.repositorio = repositorio;
    }

    public Cliente registrar(String id, String nombre) throws DatoInvalidoException, IdDuplicadoException {
        Cliente cliente = new Cliente(id, nombre);
        repositorio.guardar(cliente);
        return cliente;
    }

    public Cliente buscar(String id) throws ClienteNoEncontradoException {
        Cliente cliente = repositorio.buscarPorId(id);
        if (cliente == null) {
            throw new ClienteNoEncontradoException("No existe el cliente " + id + ".");
        }
        return cliente;
    }

    public List<Cliente> listar() {
        return repositorio.listar();
    }
}