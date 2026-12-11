package com.krakedev.financiero.JUnitTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TransferirJUnitTest {
	@Test
    void transferir_conSaldoSuficiente_debeActualizarAmbasCuentasYRetornarTrue() {
        Banco banco = new Banco();
        Cuenta origen = banco.crearCuenta(new Cliente("0955555555", "Lucía", "Solís"));
        Cuenta destino = banco.crearCuenta(new Cliente("0966666666", "Andrés", "Reyes"));
        banco.depositar(250.0, origen);

        assertTrue(banco.transferir(origen, destino, 90.0));
        assertEquals(160.0, origen.getSaldoActual());
        assertEquals(90.0, destino.getSaldoActual());
    }

    @Test
    void transferir_sinSaldoSuficienteOMontoInvalido_debeRetornarFalse() {
        Banco banco = new Banco();
        Cuenta origen = banco.crearCuenta(new Cliente("0955555555", "Lucía", "Solís"));
        Cuenta destino = banco.crearCuenta(new Cliente("0966666666", "Andrés", "Reyes"));
        banco.depositar(50.0, origen);
        banco.depositar(30.0, destino);

        assertFalse(banco.transferir(origen, destino, 100.0));
        assertFalse(banco.transferir(origen, destino, 0.0));
        assertFalse(banco.transferir(origen, destino, -10.0));
        assertEquals(50.0, origen.getSaldoActual());
        assertEquals(30.0, destino.getSaldoActual());
    }
}
