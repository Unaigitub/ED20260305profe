package jcolonia.daw2025.tablasmvc;

import java.util.List;
import java.util.Scanner;

/**
 * Proporciona herramientas generales de interacción con el usuario por consola.
 * Incluye métodos para mostrar textos, avisos y leer datos.
 */
public class VistaGeneral {
	/** Formato para mensajes informativos normales. */
	private static String FORMATO_PRINTF_MOSTRARTEXTO = "%s%n";
	/** Formato para mensajes de advertencia o error. */
	private static String FORMATO_PRINTF_MOSTRARAVISO = "AVISO: %s%n";
	
	/** Escáner único para la entrada de datos. */
	private static Scanner sc = new Scanner(System.in);

	/**
	 * Muestra el texto que queramos por la salida estándar.
	 * @param texto la cadena de texto deseada
	 */
	public static void mostrarTexto(String texto) {
		System.out.printf(FORMATO_PRINTF_MOSTRARTEXTO, texto);
	}

	/**
	 * Muestra un aviso en caso de que pase algo inesperado.
	 * @param texto la cadena de texto del aviso
	 */
	public static void mostrarAviso(String texto) {
		System.err.printf(FORMATO_PRINTF_MOSTRARAVISO, texto);
	}

	/**
	 * Muestra un título de primer nivel destacado.
	 * @param texto el título
	 */
	public static void mostrarTitulo1(String texto) {
		System.out.println("\n=== " + texto.toUpperCase() + " ===");
	}

	/**
	 * Pide al usuario un número entero.
	 * @param texto mensaje de invitación
	 * @return el número introducido
	 */
	public static int pedirNumero(String texto) {
		System.out.print(texto + ": ");
		int valor = 0;
		try {
			valor = Integer.parseInt(sc.nextLine());
		} catch (NumberFormatException e) {
			mostrarAviso("Debe introducir un número válido.");
		}
		return valor;
	}

	/**
	 * Detiene la ejecución hasta que el usuario pulse Intro.
	 * @param texto mensaje de pausa
	 */
	public static void pausa(String texto) {
		System.out.println("\n" + texto);
		sc.nextLine();
	}

	/**
	 * Muestra una lista de cadenas línea a línea.
	 * @param lista la colección de textos a mostrar
	 */
	public static void mostrarLista(List<String> lista) {
		for (String elemento : lista) {
			System.out.println(elemento);
		}
	}
}