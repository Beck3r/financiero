package com.krakedev.financiero.JUnitTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class RetirarJUnity {
	@Test
    void retirar_conMontoValidoYSuficienteSaldo_debeDescontarYRetornarTrue() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("0944444444", "Diego", "Paz"));
        banco.depositar(200.0, cuenta);

        assertTrue(banco.retirar(75.0, cuenta));
        assertEquals(125.0, cuenta.getSaldoActual());
    }

    @Test
    void retirar_conMontoMayorAlSaldoOInvalido_debeRetornarFalse() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("0944444444", "Diego", "Paz"));
        banco.depositar(60.0, cuenta);

        assertFalse(banco.retirar(100.0, cuenta));
        assertFalse(banco.retirar(0.0, cuenta));
        assertFalse(banco.retirar(-15.0, cuenta));
        assertEquals(60.0, cuenta.getSaldoActual());
    }
}
