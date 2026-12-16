package org.example.model;

public record Cripto(double monto) implements MedioPago {

    public Cripto {
        MedioPago.validarMonto(monto);
    }

}
