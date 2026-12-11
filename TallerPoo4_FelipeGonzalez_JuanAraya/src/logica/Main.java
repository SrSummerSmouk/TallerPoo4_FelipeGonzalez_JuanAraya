package logica;

import java.io.File;
import java.util.Scanner;
import gui.VentanaPrincipal;

/**
 * Punto de entrada de la aplicación SPOOtify.
 */
public class Main {

	/**
	 * Inicializa el sistema, carga la biblioteca desde texto y abre la ventana principal.
	 *
	 * @param args Argumentos de línea de comandos.
	 */
	public static void main(String[] args) {
		Sistema sistema = Sistema.getInstancia();
		cargarArchivo(sistema, "biblioteca.txt");

		VentanaPrincipal ventana = new VentanaPrincipal();
		ventana.setVisible(true);
	}

	/**
	 * Lee el archivo de texto de la biblioteca línea por línea de forma segura.
	 *
	 * @param sistema Instancia del controlador principal.
	 * @param txt     Ruta al archivo biblioteca.txt.
	 */
	public static void cargarArchivo(Sistema sistema, String txt) {
		try (Scanner sc = new Scanner(new File(txt))) {
			while (sc.hasNextLine()) {
				String linea = sc.nextLine();
				if (!linea.trim().isEmpty()) {
					sistema.agregarDesdeLinea(linea);
				}
			}
		} catch (Exception e) {
			System.out.println("Error al leer " + txt);
		}
	}
}
