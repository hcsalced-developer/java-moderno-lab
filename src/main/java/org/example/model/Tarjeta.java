package org.example.model;

public record Tarjeta (double monto, boolean internacional) implements MedioPago {

    public Tarjeta {
        MedioPago.validarMonto(monto);
    }


}