package com.krakedev.financiero.JUnitTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class DepositarJUnit {
	@Test
    void depositar_conMontoValido_debeAumentarSaldoYRetornarTrue() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("0933333333", "Valeria", "Nieto"));

        assertTrue(banco.depositar(150.0, cuenta));
        assertEquals(150.0, cuenta.getSaldoActual());
    }

    @Test
    void depositar_conMontoInvalido_debeRetornarFalseYNoModificarSaldo() {
        Banco banco = new Banco();
        Cuenta cuenta = banco.crearCuenta(new Cliente("0933333333", "Valeria", "Nieto"));
        banco.depositar(100.0, cuenta);

        assertFalse(banco.depositar(0.0, cuenta));
        assertFalse(banco.depositar(-20.0, cuenta));
        assertFalse(banco.depositar(50.0, null));
        assertEquals(100.0, cuenta.getSaldoActual());
    }
}
