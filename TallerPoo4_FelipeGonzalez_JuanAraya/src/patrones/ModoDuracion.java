package patrones;

import dominio.Cancion;
import java.util.ArrayList;
import java.util.Comparator;

public class ModoDuracion implements ModoReproduccion {
    @Override
    public ArrayList<Cancion> ordenarPendientes(ArrayList<Cancion> pendientes) {
    	if (pendientes == null) return new ArrayList<>();
        ArrayList<Cancion> copia = new ArrayList<>(pendientes);
        copia.sort(Comparator.comparingDouble(Cancion::getDuracionSegundos));
        return copia;
    }
    @Override
    public String getNombreModo() { 
    	return "Según duración"; 
    	}
}