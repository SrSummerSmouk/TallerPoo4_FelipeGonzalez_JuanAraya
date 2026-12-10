package dominio;

import patrones.AudioVisitor;

public class EpPodcast extends Audio{
	
	private String nombrePodcast;
    private int numeroEpisodio;
    private Podcast podcastPadre;

    public EpPodcast(String tituloEpisodio, String nombrePodcast, int numeroEpisodio, String rutaSonido, String rutaPortada) {
        super(tituloEpisodio, rutaSonido, rutaPortada);
        this.nombrePodcast = nombrePodcast;
        this.numeroEpisodio = numeroEpisodio;
    }

    @Override
    public void aceptar(AudioVisitor visitor) {
        visitor.visitarEpPodcast(this);
    }

    @Override
    public String getDetalleSubtitulo() {
        return nombrePodcast + " (Ep= " + numeroEpisodio + ")";
    }

    public String getNombrePodcast() { 
    	return nombrePodcast; 
    	}
    
    public int getNumeroEpisodio() {
    	return numeroEpisodio; 
    	}
    
    public Podcast getPodcastPadre() { 
    	return podcastPadre; 
    	}
    
    public void setPodcastPadre(Podcast podcastPadre) { 
    	this.podcastPadre = podcastPadre; 
    	}

	@Override
	public String toString() {
		return "EpPodcast [nombrePodcast=" + nombrePodcast + ", numeroEpisodio=" + numeroEpisodio + ", Titulo= "
				+ titulo + "]";
	}


}
