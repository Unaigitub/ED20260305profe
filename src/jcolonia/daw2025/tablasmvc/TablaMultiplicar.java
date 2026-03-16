package jcolonia.daw2025.tablasmvc;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una tabla de multiplicar. Contiene el número base y genera
 * las líneas de texto correspondientes a la tabla del 0 al 10.
 * * @author Tu Nombre
 */
public class TablaMultiplicar {
	/** El número del cual se calcula la tabla. */
	private int numero;
	/** Lista de cadenas con las líneas de la tabla (ej. "4 x 1 = 4"). */
	private List<String> listaTextos;

	/**
	 * Crea una nueva tabla para un número específico.
	 * @param numero el valor base de la tabla
	 */
	public TablaMultiplicar(int numero) {
		this.numero = numero;
		this.listaTextos = new ArrayList<>();
	}

	/**
	 * Genera las líneas de texto de la tabla de multiplicar y las
	 * almacena en la lista interna.
	 */
	public void generarTabla() {
		listaTextos.clear();
		for (int i = 0; i <= 10; i++) {
			listaTextos.add(String.format("%d x %d = %d", numero, i, (numero * i)));
		}
	}

	/**
	 * Devuelve la lista de textos preparada para ser guardada en un archivo.
	 * @return la lista de líneas de la tabla
	 */
	public List<String> toListaExportacion() {
		return listaTextos;
	}

	/**
	 * Devuelve la lista de textos preparada para ser mostrada en pantalla.
	 * @return la lista de líneas de la tabla
	 */
	public List<String> toListaPantalla() {
		return listaTextos;
	}

	/**
	 * Representación textual básica de la tabla.
	 * @return descripción de la tabla
	 */
	@Override
	public String toString() {
		return "Tabla del " + numero;
	}
	
	/**
	 * Informa del número base de la tabla actual.
	 * @return el número base
	 */
	public int getNumero() {
		return numero;
	}
}