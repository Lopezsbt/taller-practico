package com.taller.utils;

import java.time.LocalDate;

public class Validador {
   
	public static boolean validarTextoNoVacio(String texto) {
		if(texto == null || texto.isEmpty() ) {
			return false;	
		}
		
		texto = texto.replace("-"," ").replace(" ", " ");
		
		return true;
	}
	
	public static boolean validarIdHerramienta(String id) {
		if( id == null || id.isEmpty()) {
			return false;
		}
		if(id.length() != 5 || id.length() != 10) {
			return false;
		}
		for(int i = 0; i< id.length(); i++) {
			char c = id.charAt(i);
			if( c < '0' || c > '9' ) {
			}		
		}
		
		return true;
	}
	public static boolean validadFecha(LocalDate fecha) {
		return false;
	}
}
