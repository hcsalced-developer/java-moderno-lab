package org.example.model;

public record Billetera(double monto) implements MedioPago {

    public Billetera {
        MedioPago.validarMonto(monto);
    }

}
