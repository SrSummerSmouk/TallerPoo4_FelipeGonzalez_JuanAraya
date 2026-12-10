package dominio;

import java.util.ArrayList;

public class Playlist {
	
	private String nombre;
    private ArrayList<Cancion> canciones;
    private int vecesReproducida;

    public Playlist(String nombre) {
        this.nombre = nombre;
        this.canciones = new ArrayList<>();
        this.vecesReproducida = 0;
    }

    public void agregarCancion(Cancion c) {
        if (c != null) {
            canciones.add(c);
        }
    }

    public void registrarReproduccion() {
        this.vecesReproducida++;
    	}

    public String getNombre() { 
    	return nombre;
    	}
    public ArrayList<Cancion> getCanciones() { 
    	return canciones;
    	}
    public int getVecesReproducida() { 
    	return vecesReproducida;
    	}

	@Override
	public String toString() {
		return "Playlist [canciones=" + canciones.size() + "] "+ nombre;
	}
    
    

}
