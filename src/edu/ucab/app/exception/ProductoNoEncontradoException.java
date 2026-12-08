package edu.ucab.app.exception;

public class ProductoNoEncontradoException extends NegocioException {
    public ProductoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
