package logica;

import java.io.File;
import java.util.Scanner;
import gui.VentanaPrincipal;

public class Main {

	public static void main(String[] args) {
		Sistema sistema = (Sistema) Sistema.getInstancia();
		cargarArchivo(sistema, "biblioteca.txt");

		VentanaPrincipal ventana = new VentanaPrincipal();
		// esto es para gui pero ni lo tengo aun.
		ventana.setVisible(true);
	}

	public static void cargarArchivo(Sistema sistema, String txt) {
		try {
			Scanner sc = new Scanner(new File(txt));
			while (sc.hasNextLine()) {
				String linea = sc.nextLine();
				if (!linea.trim().isEmpty()) {
					sistema.agregarDesdeLinea(linea);
				}
			}
			sc.close();
		} catch (Exception e) {
			System.out.println("Error al leer " + txt);
		}
	}
}
