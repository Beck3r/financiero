package com.krakedev.financiero.JUnitTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class CrearCuentaJUnit {
	
	@Test
	void crearCuenta_debeCrearCuentasConCodigosConsecutivos() {
        Banco banco = new Banco();
        Cliente cliente1 = new Cliente("0911111111", "Sofía", "Ríos");
        Cliente cliente2 = new Cliente("0922222222", "Mateo", "Cruz");

        Cuenta cuenta1 = banco.crearCuenta(cliente1);
        Cuenta cuenta2 = banco.crearCuenta(cliente2);
        Cuenta cuenta3 = banco.crearCuenta(cliente1);
        
        assertEquals("1000", cuenta1.getId());
        assertEquals("A", cuenta1.getTipo());
        assertEquals(cliente1, cuenta1.getPropietario());

        assertEquals("1001", cuenta2.getId());
        assertEquals("A", cuenta2.getTipo());
        assertEquals(cliente2, cuenta2.getPropietario());

        assertEquals("1002", cuenta3.getId());
        assertEquals(1003, banco.getUltimoCodigo());

    }
}
