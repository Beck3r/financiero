package com.krakedev.financiero.entidades;

public class TestCuenta {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cliente propietario = new Cliente();
		Cuenta cta = new Cuenta("201");
		cta.setPropietario(propietario);
		
		cta.imprimir();
	}

}
