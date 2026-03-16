package jcolonia.daw2025.tablasmvc;

/**
 * Núcleo de aplicación de consola de texto con menús. Aplicación
 * de texto usando tablas de multiplicar infantiles clásicas. 
 */
public class ControlTablaMultiplicar {
	/** Opciones del menú principal. */
	private static final String[] OPCIONES_MENÚ_PRINCIPAL = {
		"Mostrar la tabla",
		"Cambiar la tabla",
		"Exportar la tabla"
	};

	public static final String FORMATO_RUTA_ARCHIVO_EXPORTACIÓN = "tabla del %02d.txt";
	private TablaMultiplicar tabla;

	public ControlTablaMultiplicar() {
		init();
	}

	public void init() {
		cambiarTabla();
	}

	public void buclePrincipal() {
		VistaMenu menú = new VistaMenu("Tablas de multiplicar", OPCIONES_MENÚ_PRINCIPAL);
		int opción;

		do {
			menú.mostrarOpciones();
			opción = menú.pedirOpción();

			switch (opción) {
				case 1 -> mostrarTabla();
				case 2 -> cambiarTabla();
				case 3 -> exportarTabla();
				case 0 -> VistaGeneral.mostrarTexto("Saliendo...");
				default -> opciónNoDisponible();
			}
		} while (opción != 0);

		VistaGeneral.mostrarAviso("FIN");
	}

	/**
	 * Muestra por pantalla la tabla activa actual.
	 */
	private void mostrarTabla() {
		if (tabla != null) {
			VistaGeneral.mostrarTitulo1(tabla.toString());
			VistaGeneral.mostrarLista(tabla.toListaPantalla());
			VistaGeneral.pausa("Pulse Intro para continuar...");
		}
	}

	/**
	 * Solicita un nuevo número al usuario y genera una nueva tabla.
	 */
	private void cambiarTabla() {
		int n = VistaGeneral.pedirNumero("Introduzca el número para la tabla");
		tabla = new TablaMultiplicar(n);
		tabla.generarTabla();
	}

	/**
	 * Exporta la tabla actual a un archivo de texto.
	 */
	private void exportarTabla() {
		String nombreArchivo = String.format(FORMATO_RUTA_ARCHIVO_EXPORTACIÓN, tabla.getNumero());
		// Aquí iría la llamada a una clase de gestión de archivos si fuera necesario
		VistaGeneral.mostrarTexto("Exportando a: " + nombreArchivo);
		// ExportacionArchivo.guardar(nombreArchivo, tabla.toListaExportacion());
	}

	private void opciónNoDisponible() {
		VistaGeneral.mostrarAviso("Opción no válida.");
	}
}