package dominio;

import patrones.AudioVisitor;

public abstract class Audio {

	/*
	 * la clase abstracta para el audio reproducible.
	 */
	protected double segundosEscuchados;
	protected String titulo;
	protected String rutaSonido;
	protected String rutaPortada;
	protected double duracionSegundos;
	protected int vecesReproducido;
	protected int vecesSaltado;

	public Audio(String titulo, String rutaSonido, String rutaPortada) {
		this.titulo = titulo;
		this.rutaSonido = rutaSonido;
		this.rutaPortada = rutaPortada;
		this.duracionSegundos = 0;
		this.vecesReproducido = 0;
		this.vecesSaltado = 0;
		this.segundosEscuchados = 0;
	}

	public abstract void aceptar(AudioVisitor visitor);

	public abstract String getDetalleSubtitulo();

	public void registrarReproduccion() {
		this.vecesReproducido++;
	}

	public void registrarSalto() {
		this.vecesSaltado++;
	}

	// Getters y Setters
	public String getTitulo() {
		return titulo;
	}

	public String getRutaSonido() {
		return rutaSonido;
	}

	public String getRutaPortada() {
		return rutaPortada;
	}

	public double getDuracionSegundos() {
		return duracionSegundos;
	}

	public void setDuracionSegundos(double duracionSegundos) {
		this.duracionSegundos = duracionSegundos;
	}

	public int getVecesReproducido() {
		return vecesReproducido;
	}

	public int getVecesSaltado() {
		return vecesSaltado;
	}

	public void agregarSegundosEscuchados(double segundos) {
		if (segundos > 0)
			this.segundosEscuchados += segundos;
	}

	public double getSegundosEscuchados() {
		return segundosEscuchados;
	}

}
