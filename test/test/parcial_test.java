package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import negocio.parcial;

public class parcial_test {

    parcial p = new parcial();


    @Test
    void potenciaNormal() {

        assertEquals(
                8,
                p.potencia(2,3));
    }


    @Test
    void potenciaConCero() {

        assertEquals(
                1,
                p.potencia(5,0));
    }


    @Test
    void baseNegativa() {

        assertEquals(
                -8,
                p.potencia(-2,3));
    }


    @Test
    void exponenteNegativo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> p.potencia(2,-1));
    }


    @Test
    void ceroElevadoCero() {

        assertThrows(
                IllegalArgumentException.class,
                () -> p.potencia(0,0));
    }


    @Test
    void desbordamiento() {

        assertThrows(
                ArithmeticException.class,
                () -> p.potencia(2,31));
    }
}