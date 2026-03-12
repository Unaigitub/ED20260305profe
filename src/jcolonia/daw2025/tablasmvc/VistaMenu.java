package jcolonia.daw2025.tablasmvc;

/**
 * Gestiona la visualización de un menú de opciones y la captura de la selección.
 */
public class VistaMenu extends VistaGeneral {
	private String titulo;
	private String[] opciones;

	/**
	 * Inicializa el menú con un título y las opciones disponibles.
	 * @param titulo nombre del menú
	 * @param opciones array de textos con las opciones
	 */
	public VistaMenu(String titulo, String[] opciones) {
		this.titulo = titulo;
		this.opciones = opciones;
	}

	/**
	 * Muestra el título del menú y la lista numerada de opciones.
	 */
	public void mostrarOpciones() {
		mostrarTitulo1(titulo);
		for (int i = 0; i < opciones.length; i++) {
			System.out.printf("%d) %s%n", (i + 1), opciones[i]);
		}
		System.out.println("0) Salir");
	}

	/**
	 * Solicita al usuario que elija una opción del menú.
	 * @return el número de opción elegido
	 */
	public int pedirOpción() {
		return pedirNumero("Elija opción");
	}
}