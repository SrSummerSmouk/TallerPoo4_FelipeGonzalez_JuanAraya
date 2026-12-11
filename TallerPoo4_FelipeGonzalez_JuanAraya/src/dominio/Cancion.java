package dominio;

import patrones.AudioVisitor;

public class Cancion extends Audio {

	private String artista;
	private String genero;

	public Cancion(String titulo, String artista, String genero, String rutaSonido, String rutaPortada) {
		super(titulo, rutaSonido, rutaPortada);
		this.artista = artista;
		this.genero = genero;
	}

	@Override
	public void aceptar(AudioVisitor visitor) {
		visitor.visitarCancion(this);

	}

	@Override
	public String getDetalleSubtitulo() {

		return artista + " ° " + genero;
	}

	public String getArtista() {
		return artista;
	}

	public String getGenero() {
		return genero;
	}

	@Override
	public String toString() {
		return "Cancion: " + titulo + " [artista=" + artista + ", genero=" + genero + "]";
	}

	public double getSegundosEscuchados() {
		// TODO Auto-generated method stub
		return 0;
	}

}
