package edu.ucab.app.model;

import edu.ucab.app.exception.DatoInvalidoException;

public class Cliente extends Entidad {
    private final String nombre;

    public Cliente(String id, String nombre) throws DatoInvalidoException {
        super(id);
        if (id == null || id.equals("")) {
            throw new DatoInvalidoException("El identificador del cliente no puede estar vacio.");
        }
        if (nombre == null || nombre.equals("")) {
            throw new DatoInvalidoException("El nombre del cliente no puede estar vacio.");
        }
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return getId() + " - " + nombre;
    }
}