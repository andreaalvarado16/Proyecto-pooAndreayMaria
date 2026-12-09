package edu.ucab.app.model.entrega;

public class RetiroEnEstablecimiento implements EstrategiaEntrega {
    @Override
    public String getNombre() {
        return "RETIRO";
    }

    @Override
    public double calcularCosto(double subtotal) {
        return 0;
    }
}
