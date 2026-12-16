package org.example.model;

public record Transferencia(double monto) implements MedioPago {

    public Transferencia {
        MedioPago.validarMonto(monto);
    }

}
