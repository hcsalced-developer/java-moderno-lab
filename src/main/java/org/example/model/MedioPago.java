package org.example.model;

public sealed interface MedioPago permits Tarjeta, Transferencia, Billetera, Cripto {

    double monto();

    static void validarMonto(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que 0");
        }
    }

}
