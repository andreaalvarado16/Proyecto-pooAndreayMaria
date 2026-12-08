package edu.ucab.app.model;

import edu.ucab.app.exception.DatoInvalidoException;

public class Producto extends Entidad {
    private final String descripcion;
    private final double precio;

    public Producto(String id, String descripcion, double precio) throws DatoInvalidoException {
        super(id);
        if (id == null || id.equals("")) {
            throw new DatoInvalidoException("El identificador del producto no puede estar vacio.");
        }
        if (descripcion == null || descripcion.equals("")) {
            throw new DatoInvalidoException("La descripcion del producto no puede estar vacia.");
        }
        if (precio <= 0) {
            throw new DatoInvalidoException("El precio debe ser mayor que cero.");
        }
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return getId() + " - " + descripcion + " ($" + precio + ")";
    }
}
