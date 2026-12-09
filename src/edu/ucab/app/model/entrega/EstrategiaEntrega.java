package edu.ucab.app.model.entrega;

public interface EstrategiaEntrega {
    String getNombre();

    double calcularCosto(double subtotal);
}