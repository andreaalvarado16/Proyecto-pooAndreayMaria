package edu.ucab.app.model.entrega;

public class EntregaExpress implements EstrategiaEntrega {
    @Override
    public String getNombre() {
        return "EXPRESS";
    }

    @Override
    public double calcularCosto(double subtotal) {
        return 10 + subtotal * 0.05;
    }
}
