package patrones;

import dominio.Cancion;
import java.util.ArrayList;
import java.util.Collections;

public class ModoAleatorio implements ModoReproduccion {
    @Override
    public ArrayList<Cancion> ordenarPendientes(ArrayList<Cancion> pendientes) {
    	if (pendientes == null) return new ArrayList<>();
        ArrayList<Cancion> copia = new ArrayList<>(pendientes);
        Collections.shuffle(copia);
        return copia;
    }
    @Override
    public String getNombreModo() { 
    	return "Aleatorio"; 
    	}
}
