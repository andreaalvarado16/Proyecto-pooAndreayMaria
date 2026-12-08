package edu.ucab.app.model;

public class EstadoPedido {
    public static final String CREADO = "CREADO";
    public static final String CONFIRMADO = "CONFIRMADO";
    public static final String PROCESADO = "PROCESADO";
    public static final String CANCELADO = "CANCELADO";

    private EstadoPedido() {
    }

    public static boolean esValido(String estado) {
        return CREADO.equals(estado) || CONFIRMADO.equals(estado)
                || PROCESADO.equals(estado) || CANCELADO.equals(estado);
    }
}