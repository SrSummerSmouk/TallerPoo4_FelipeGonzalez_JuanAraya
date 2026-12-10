package patrones;

import java.util.ArrayList;

import dominio.Cancion;

public interface ModoReproduccion {
    ArrayList<Cancion> ordenarPendientes(ArrayList<Cancion> pendientes);
    String getNombreModo();
}
