package org.example.application.service;

import org.example.model.*;

public class CalculadoraComision {

    public double calcularComision(MedioPago medioPago) {
        return switch (medioPago) {
            case Tarjeta(double monto, boolean internacional) when internacional -> monto * 0.05;
            case Tarjeta(double monto, _) -> monto * 0.03;
            case Transferencia t ->  1.5;
            case Billetera(double monto) when monto < 10 -> 0.0;
            case Billetera(double monto) -> monto * 0.02;
            case Cripto(double monto) -> monto * 0.01;
        };
    }

}
