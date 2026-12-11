package dominio;

import patrones.AudioVisitor;

/**
 * Representa una canción dentro de la biblioteca musical
 */
public class Cancion extends Audio {

	private String artista;
	private String genero;

	/**
	 * Crea una nueva instancia de Cancion.
	 *
	 * @param titulo      Título de la canción.
	 * @param artista     Nombre del artista o banda.
	 * @param genero      Género musical.
	 * @param rutaSonido  Ruta al archivo .wav.
	 * @param rutaPortada Ruta a la imagen de portada.
	 */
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
		return artista + " • " + genero;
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
}
