package edu.ucab.app.exception;

public class ClienteNoEncontradoException extends NegocioException {
    public ClienteNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}