package dominio;

import java.util.ArrayList;
import java.util.Comparator;

public class Podcast {
    private String nombre;
    private ArrayList<EpPodcast> episodios;

    public Podcast(String nombre) {
        this.nombre = nombre;
        this.episodios = new ArrayList<>();
    }

    public void agregarEpisodio(EpPodcast episodio) {
        episodio.setPodcastPadre(this);
        episodios.add(episodio);
        episodios.sort(Comparator.comparingInt(EpPodcast::getNumeroEpisodio));
    }

    //esto retorna el siguiente episodio, si es el último reinicia desde el primero
    public EpPodcast obtenerSiguienteEpisodio(EpPodcast actual) {
        if (episodios.isEmpty()) return null;
        int idx = episodios.indexOf(actual);
        if (idx == -1 || idx + 1 >= episodios.size()) {
            return episodios.get(0);
        }
        return episodios.get(idx + 1);
    }

    public String getNombre() { 
    	return nombre; 
    	}
    public ArrayList<EpPodcast> getEpisodios() {
    	return episodios; 
    	}
}
