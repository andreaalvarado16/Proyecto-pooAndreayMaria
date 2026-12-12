package edu.ucab.app.repository;

import edu.ucab.app.exception.IdDuplicadoException;
import edu.ucab.app.model.Entidad;

import java.util.List;

public interface Repositorio<T extends Entidad> {
    void guardar(T entidad) throws IdDuplicadoException;

    T buscarPorId(String id); // devuelve null si no existe

    List<T> listar();
}
