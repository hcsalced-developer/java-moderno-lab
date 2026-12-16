package org.example.application.service;

import org.example.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraComisionTest {


    @Test
    void tarjetaInternacionalCobraCincoPorCiento() {
        //Arrange
        CalculadoraComision calculadoraComision = new CalculadoraComision();
        MedioPago tarjeta = new Tarjeta(1000, true);

        //Act
        double comision = calculadoraComision.calcularComision(tarjeta);

        //Assert
        assertEquals(50.0, comision, 0.0001);
    }

    @Test
    void tarjetaNoInternacionaCobraTresPorCiento() {
        //Arrange
        CalculadoraComision calculadoraComision = new CalculadoraComision();
        MedioPago tarjeta = new Tarjeta(1000, false);

        //Act
        double comision = calculadoraComision.calcularComision(tarjeta);

        //Assert
        assertEquals(30.0, comision, 0.0001);
    }

    @Test
    void transferenciaUnoPuntoCinco() {
        //Arrange
        CalculadoraComision calculadoraComision = new CalculadoraComision();
        MedioPago transferencia = new Transferencia(1000);

        //Act
        double comision = calculadoraComision.calcularComision(transferencia);

        //Assert
        assertEquals(1.5, comision, 0.0001);
    }

    @Test
    void billeteraMontoMenorADiez() {
        //Arrange
        CalculadoraComision calculadoraComision = new CalculadoraComision();
        MedioPago billetera = new Billetera(9);

        //Act
        double comision = calculadoraComision.calcularComision(billetera);

        //Assert
        assertEquals(00.0, comision, 0.0001);
    }


    @Test
    void billeteraMontoSuperiorANueve() {
        //Arrange
        CalculadoraComision calculadoraComision = new CalculadoraComision();
        MedioPago Billetera = new Billetera(1000);

        //Act
        double comision = calculadoraComision.calcularComision(Billetera);

        //Assert
        assertEquals(20.0, comision, 0.0001);
    }

    @Test
    void billeteraMontoEsDiez() {
        //Arrange
        CalculadoraComision calculadoraComision = new CalculadoraComision();
        MedioPago Billetera = new Billetera(10);

        //Act
        double comision = calculadoraComision.calcularComision(Billetera);

        //Assert
        assertEquals(0.2, comision, 0.0001);
    }

    @Test
    void criptoComisionUno() {
        //Arrange
        CalculadoraComision calculadoraComision = new CalculadoraComision();
        MedioPago cripto = new Cripto(10);

        //Act
        double comision = calculadoraComision.calcularComision(cripto);

        //Assert
        assertEquals(0.1, comision, 0.0001);
    }

    @Test
    void errorMontoMenorACero() {
        //Arrange
        double montoInvalido = -5;

        //Assert
        assertThrows(IllegalArgumentException.class, () -> new Billetera(montoInvalido));
    }

    @Test
    void montoCeroLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Billetera(0));
    }


}