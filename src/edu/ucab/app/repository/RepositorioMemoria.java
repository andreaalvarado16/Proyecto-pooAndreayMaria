package edu.ucab.app.repository;

import edu.ucab.app.exception.IdDuplicadoException;
import edu.ucab.app.model.Entidad;

import java.util.ArrayList;
import java.util.List;

public class RepositorioMemoria<T extends Entidad> implements Repositorio<T> {
    private final List<T> datos = new ArrayList<T>();

    @Override
    public void guardar(T entidad) throws IdDuplicadoException {
        if (buscarPorId(entidad.getId()) != null) {
            throw new IdDuplicadoException("Ya existe un registro con el id " + entidad.getId() + ".");
        }
        datos.add(entidad);
    }

    @Override
    public T buscarPorId(String id) {
        for (T entidad : datos) {
            if (entidad.getId().equals(id)) {
                return entidad;
            }
        }
        return null;
    }

    @Override
    public List<T> listar() {
        return new ArrayList<T>(datos);
    }
}