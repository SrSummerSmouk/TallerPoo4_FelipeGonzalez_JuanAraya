package patrones;

import dominio.Cancion;
import java.util.ArrayList;

public class ModoNormal implements ModoReproduccion {
	@Override
	public ArrayList<Cancion> ordenarPendientes(ArrayList<Cancion> pendientes) {
		if (pendientes == null)
			return new ArrayList<>();
		return new ArrayList<>(pendientes);
	}

	@Override
	public String getNombreModo() {
		return "Normal";
	}
}
