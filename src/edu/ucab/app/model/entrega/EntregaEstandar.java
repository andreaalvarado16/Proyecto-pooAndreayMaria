package edu.ucab.app.model.entrega;

public class EntregaEstandar implements EstrategiaEntrega {
    @Override
    public String getNombre() {
        return "ESTANDAR";
    }

    @Override
    public double calcularCosto(double subtotal) {
        return 5;
    }

}