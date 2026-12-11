package logica;

import patrones.*;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;
import java.util.ArrayList;
import dominio.*;

/**
 * Controlador principal del sistema (Patrón Singleton). Gestiona la biblioteca,
 * playlists, reproducción, ecualización y estadísticas.
 */
public class Sistema {
	private static Sistema instancia;

	private ArrayList<Audio> biblioteca;
	private ArrayList<Podcast> podcasts;
	private ArrayList<Playlist> playlists;
	private ArrayList<EstrategiaEcualizador> presets;

	private EstrategiaEcualizador presetActual;
	private ModoReproduccion modoActual;

	private Playlist playlistActual;
	private ArrayList<Cancion> colaReproduccion;
	private int indiceCola;

	private Audio audioActual;
	private Clip clip;
	private AudioFormat formatoActual;
	private byte[] datosOriginales;
	private byte[] datosEcualizados;

	private boolean estaPausado;
	private double ultimoSegundo;

	private Sistema() {
		biblioteca = new ArrayList<>();
		podcasts = new ArrayList<>();
		playlists = new ArrayList<>();
		colaReproduccion = new ArrayList<>();
		indiceCola = -1;
		estaPausado = false;
		ultimoSegundo = 0;

		inicializarPresets();
		modoActual = new ModoNormal();
	}

	/**
	 * Retorna la única instancia activa del sistema.
	 *
	 * @return Instancia Singleton de {@link Sistema}.
	 */
	public static Sistema getInstancia() {
		if (instancia == null) {
			instancia = new Sistema();
		}
		return instancia;
	}

	private void inicializarPresets() {
		presets = new ArrayList<>();
		presets.add(new EcualizadorBandas("Flat", 1.0, 1.0, 1.0));
		presets.add(new EcualizadorBandas("Bass Boost", 2.0, 1.0, 1.0));
		presets.add(new EcualizadorBandas("High Boost", 1.0, 1.0, 2.0));
		presets.add(new EcualizadorBandas("Vocal", 0.6, 1.6, 0.8));
		presets.add(new EcualizadorBandas("Clásica", 1.2, 1.0, 1.5));
		presets.add(new EcualizadorBandas("Jazz", 1.4, 0.8, 1.2));
		presets.add(new EcualizadorBandas("Pop", 0.8, 1.4, 1.2));
		presets.add(new EcualizadorBandas("Rock", 1.8, 0.7, 1.6));
		presetActual = presets.get(0);
	}

	/**
	 * Parsea una línea de biblioteca.txt, crea el audio mediante Factory y lo
	 * registra.
	 *
	 * @param linea Línea con formato separado por punto y coma.
	 */
	public void agregarDesdeLinea(String linea) {
		try {
			Audio audio = AudioFactory.crearAudio(linea);
			calcularDuracion(audio);
			biblioteca.add(audio);

			if (audio instanceof EpPodcast) {
				EpPodcast ep = (EpPodcast) audio;
				Podcast p = buscarOCrearPodcast(ep.getNombrePodcast());
				p.agregarEpisodio(ep);
			}
		} catch (Exception e) {
			System.out.println("Línea no válida en biblioteca: " + linea);
		}
	}

	private Podcast buscarOCrearPodcast(String nombrePodcast) {
		for (Podcast p : podcasts) {
			if (p.getNombre().equalsIgnoreCase(nombrePodcast)) {
				return p;
			}
		}
		Podcast nuevo = new Podcast(nombrePodcast);
		podcasts.add(nuevo);
		return nuevo;
	}

	private void calcularDuracion(Audio audio) {
		try {
			File f = new File(audio.getRutaSonido());
			if (!f.exists()) {
				return;
			}
			AudioInputStream ais = AudioSystem.getAudioInputStream(f);
			AudioFormat fmt = ais.getFormat();
			double frames = ais.getFrameLength();
			if (frames > 0 && fmt.getFrameRate() > 0) {
				audio.setDuracionSegundos(frames / fmt.getFrameRate());
			}
			ais.close();
		} catch (Exception e) {
			audio.setDuracionSegundos(0);
		}
	}

	/**
	 * Filtra la biblioteca por título, artista, género o nombre de podcast.
	 *
	 * @param texto Término de búsqueda.
	 * @return Lista de audios coincidentes.
	 */
	public ArrayList<Audio> buscarBiblioteca(String texto) {
		if (texto == null || texto.trim().isEmpty()) {
			return new ArrayList<>(biblioteca);
		}
		String q = texto.trim().toLowerCase();
		ArrayList<Audio> resultado = new ArrayList<>();
		for (Audio a : biblioteca) {
			if (a.getTitulo().toLowerCase().contains(q) || a.getDetalleSubtitulo().toLowerCase().contains(q)) {
				resultado.add(a);
			}
		}
		return resultado;
	}

	/**
	 * Crea y registra una nueva playlist vacía.
	 *
	 * @param nombre Nombre de la playlist.
	 * @return La playlist creada o {@code null} si el nombre es inválido.
	 */
	public Playlist crearPlaylist(String nombre) {
		if (nombre == null || nombre.trim().isEmpty()) {
			return null;
		}
		Playlist p = new Playlist(nombre.trim());
		playlists.add(p);
		return p;
	}

	/**
	 * Agrega una canción a una playlist (rechaza episodios de podcast).
	 *
	 * @param p Playlist destino.
	 * @param a Audio a agregar.
	 * @return {@code true} si se agregó, {@code false} si no es una canción.
	 */
	public boolean agregarCancionAPlaylist(Playlist p, Audio a) {
		if (p == null || !(a instanceof Cancion)) {
			return false;
		}
		p.agregarCancion((Cancion) a);
		return true;
	}

	/**
	 * Inicia la reproducción de una playlist aplicando el modo activo.
	 *
	 * @param p Playlist a reproducir.
	 */
	public void reproducirPlaylist(Playlist p) {
		if (p == null || p.getCanciones().isEmpty()) {
			return;
		}
		p.registrarReproduccion();
		this.playlistActual = p;
		this.colaReproduccion = modoActual.ordenarPendientes(p.getCanciones());
		this.indiceCola = 0;
		reproducirAudio(colaReproduccion.get(0));
	}

	/**
	 * Reproduce un audio individual directamente desde la biblioteca.
	 *
	 * @param a Canción o episodio de podcast seleccionado.
	 */
	public void reproducirDesdeBiblioteca(Audio a) {
		if (a == null) {
			return;
		}
		this.playlistActual = null;
		this.colaReproduccion.clear();
		this.indiceCola = -1;
		reproducirAudio(a);
	}

	private void reproducirAudio(Audio a) {
		guardarTiempoEscuchado();
		cerrarClip();
		audioActual = a;
		estaPausado = false;
		ultimoSegundo = 0;

		try {
			File f = new File(a.getRutaSonido());
			if (!f.exists()) {
				return;
			}

			AudioInputStream ais = AudioSystem.getAudioInputStream(f);
			formatoActual = ais.getFormat();
			datosOriginales = ais.readAllBytes();
			ais.close();

			datosEcualizados = presetActual.procesarAudio(datosOriginales, formatoActual);

			clip = AudioSystem.getClip();
			clip.open(formatoActual, datosEcualizados, 0, datosEcualizados.length);
			clip.start();

			a.registrarReproduccion();
			if (a.getDuracionSegundos() <= 0) {
				a.setDuracionSegundos(clip.getMicrosecondLength() / 1000000.0);
			}
		} catch (Exception e) {
			cerrarClip();
		}
	}

	private void cerrarClip() {
		if (clip != null) {
			try {
				clip.stop();
				clip.close();
			} catch (Exception e) {
			}
			clip = null;
		}
	}

	private void guardarTiempoEscuchado() {
		if (audioActual != null && clip != null) {
			double posSeg = clip.getMicrosecondPosition() / 1000000.0;
			if (posSeg > ultimoSegundo) {
				audioActual.agregarSegundosEscuchados(posSeg - ultimoSegundo);
				ultimoSegundo = posSeg;
			}
		}
	}

	/**
	 * Alterna entre pausa y reproducción del audio actual.
	 */
	public void pausarOReanudar() {
		if (clip == null || !clip.isOpen()) {
			return;
		}
		if (estaPausado) {
			clip.start();
			estaPausado = false;
		} else {
			guardarTiempoEscuchado();
			clip.stop();
			estaPausado = true;
		}
	}

	/**
	 * Avanza al siguiente audio según el contexto (playlist, podcast o biblioteca).
	 *
	 * @param manual {@code true} si el usuario presionó Siguiente (registra salto).
	 */
	public void siguiente(boolean manual) {
		if (audioActual == null) {
			return;
		}
		if (manual) {
			audioActual.registrarSalto();
		}
		if (playlistActual != null && !colaReproduccion.isEmpty()) {
			indiceCola = (indiceCola + 1) % colaReproduccion.size();
			reproducirAudio(colaReproduccion.get(indiceCola));
			return;
		}
		Podcast pod = buscarPodcastDe(audioActual);
		if (pod != null) {
			EpPodcast sig = pod.obtenerSiguienteEpisodio((EpPodcast) audioActual);
			if (sig != null) {
				reproducirAudio(sig);
			}
			return;
		}
		int idx = biblioteca.indexOf(audioActual);
		if (idx != -1 && !biblioteca.isEmpty()) {
			reproducirAudio(biblioteca.get((idx + 1) % biblioteca.size()));
		}
	}

	/**
	 * Retrocede al audio anterior en la cola o biblioteca.
	 */
	public void anterior() {
		if (audioActual == null) {
			return;
		}
		if (playlistActual != null && !colaReproduccion.isEmpty()) {
			indiceCola = (indiceCola - 1 + colaReproduccion.size()) % colaReproduccion.size();
			reproducirAudio(colaReproduccion.get(indiceCola));
			return;
		}
		int idx = biblioteca.indexOf(audioActual);
		if (idx != -1 && !biblioteca.isEmpty()) {
			reproducirAudio(biblioteca.get((idx - 1 + biblioteca.size()) % biblioteca.size()));
		}
	}

	/**
	 * Verifica si el audio actual llegó al final para avanzar automáticamente.
	 *
	 * @return {@code true} si finalizó y avanzó al siguiente.
	 */
	public boolean verificarFinAudio() {
		if (clip != null && clip.isOpen() && !estaPausado) {
			if (clip.getFrameLength() > 0 && clip.getFramePosition() >= clip.getFrameLength()) {
				siguiente(false);
				return true;
			}
		}
		return false;
	}

	private Podcast buscarPodcastDe(Audio a) {
		for (Podcast p : podcasts) {
			if (p.getEpisodios().contains(a)) {
				return p;
			}
		}
		return null;
	}

	/**
	 * Cambia el preset del ecualizador y lo aplica en tiempo real sin reiniciar el
	 * audio.
	 *
	 * @param indicePreset Índice del preset seleccionado.
	 */
	public void cambiarPreset(int indicePreset) {
		if (indicePreset < 0 || indicePreset >= presets.size()) {
			return;
		}
		presetActual = presets.get(indicePreset);

		if (clip != null && datosOriginales != null && formatoActual != null) {
			int framePos = clip.getFramePosition();
			boolean estabaSonando = !estaPausado;
			guardarTiempoEscuchado();
			cerrarClip();

			datosEcualizados = presetActual.procesarAudio(datosOriginales, formatoActual);
			try {
				clip = AudioSystem.getClip();
				clip.open(formatoActual, datosEcualizados, 0, datosEcualizados.length);
				if (framePos < clip.getFrameLength()) {
					clip.setFramePosition(framePos);
				}
				ultimoSegundo = clip.getMicrosecondPosition() / 1000000.0;
				if (estabaSonando) {
					clip.start();
				} else {
					estaPausado = true;
				}
			} catch (Exception e) {
				System.out.println("Error al cambiar preset");
			}
		}
	}

	/**
	 * Cambia la estrategia de ordenamiento y reordena solo las canciones
	 * pendientes.
	 *
	 * @param nombreModo Nombre del modo ("Normal", "Aleatorio" o "Según duración").
	 */
	public void cambiarModoReproduccion(String nombreModo) {
		if ("Aleatorio".equals(nombreModo)) {
			modoActual = new ModoAleatorio();
		} else if ("Según duración".equals(nombreModo)) {
			modoActual = new ModoDuracion();
		} else {
			modoActual = new ModoNormal();
		}
		if (playlistActual != null && indiceCola >= 0 && indiceCola + 1 < colaReproduccion.size()) {
		    ArrayList<Cancion> nuevaCola = new ArrayList<>();
		    for (int i = 0; i <= indiceCola; i++) {
		        nuevaCola.add(colaReproduccion.get(i));
		    }
		    ArrayList<Cancion> pendientes = new ArrayList<>();
		    for (int i = indiceCola + 1; i < colaReproduccion.size(); i++) {
		        pendientes.add(colaReproduccion.get(i));
		    }
		    ArrayList<Cancion> reordenadas = modoActual.ordenarPendientes(pendientes);
		    for (Cancion c : reordenadas) {
		        nuevaCola.add(c);
		    }
		    colaReproduccion = nuevaCola;
		}
	}

	/**
	 * Calcula el nivel de decibeles (dB) instantáneo a partir de las muestras
	 * ecualizadas.
	 *
	 * @return Valor en decibeles limitado entre -60.0 y 0.0 dB.
	 */
	public double obtenerDecibelesActuales() {
		if (clip == null || !clip.isOpen() || datosEcualizados == null || formatoActual == null) {
			return -60.0;
		}
		if (formatoActual.getSampleSizeInBits() != 16 || formatoActual.getFrameSize() <= 0) {
			return -60.0;
		}
		int frameActual = clip.getFramePosition();
		int byteInicio = frameActual * formatoActual.getFrameSize();
		int bytesVentana = (int) (formatoActual.getSampleRate() * 0.03) * formatoActual.getFrameSize();
		if (byteInicio < 0 || byteInicio >= datosEcualizados.length) {
			return -60.0;
		}
		int byteFin = byteInicio + bytesVentana;
		if (byteFin >= datosEcualizados.length) {
			byteFin = datosEcualizados.length - 1;
		}
		double suma = 0;
		int muestras = 0;
		for (int i = byteInicio; i + 1 <= byteFin; i += 2) {
			short muestra = (short) ((datosEcualizados[i + 1] << 8) | (datosEcualizados[i] & 0xFF));
			suma += (double) muestra * muestra;
			muestras++;
		}
		if (muestras == 0) {
			return -60.0;
		}
		double rms = Math.sqrt(suma / muestras);
		if (rms <= 1.0) {
			return -60.0;
		}
		double db = 20.0 * Math.log10(rms / 32768.0);
		if (db < -60.0) {
			return -60.0;
		}
		if (db > 0.0) {
			return 0.0;
		}
		return db;
	}

	/**
	 * Recorre la biblioteca usando {@link EstadisticaVisitor} para calcular las
	 * métricas Wrapped.
	 *
	 * @return Visitante con las estadísticas calculadas.
	 */
	public EstadisticaVisitor generarWrapped() {
		guardarTiempoEscuchado();
		EstadisticaVisitor visitor = new EstadisticaVisitor();
		for (Audio a : biblioteca) {
			a.aceptar(visitor);
		}
		return visitor;
	}

	public int getPosicionSegundos() {
		return (clip != null) ? (int) (clip.getMicrosecondPosition() / 1000000.0) : 0;
	}

	public int getDuracionSegundosActual() {
		return (clip != null) ? (int) (clip.getMicrosecondLength() / 1000000.0) : 0;
	}

	public boolean estaReproduciendo() {
		return clip != null && clip.isOpen() && !estaPausado;
	}

	public boolean estaPausado() {
		return estaPausado;
	}

	public Audio getAudioActual() {
		return audioActual;
	}

	public ArrayList<Audio> getBiblioteca() {
	    return biblioteca;
	}

	public ArrayList<Playlist> getPlaylists() {
	    return playlists;
	}

	public ArrayList<EstrategiaEcualizador> getPresets() {
	    return presets;
	}

	public EstrategiaEcualizador getPresetActual() {
		return presetActual;
	}
}