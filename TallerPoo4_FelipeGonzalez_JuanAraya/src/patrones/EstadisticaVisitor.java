package patrones;

import java.util.ArrayList;
import dominio.Cancion;
import dominio.EpPodcast;

/**
 * Implementación del patrón Visitor encargada de recorrer los elementos de audio
 * de la biblioteca para calcular las estadísticas estilo Wrapped.
 */
public class EstadisticaVisitor implements AudioVisitor {
	private double segundosTotales = 0;
	private double segundosCanciones = 0;
	private double segundosPodcasts = 0;

	private Cancion cancionMasEscuchada = null;
	private int maxReproducciones = 0;

	private Cancion cancionMasSaltada = null;
	private int maxSaltos = 0;

	private ArrayList<String> artistas = new ArrayList<>();
	private ArrayList<Integer> conteoArtistas = new ArrayList<>();

	private ArrayList<String> generos = new ArrayList<>();
	private ArrayList<Integer> conteoGeneros = new ArrayList<>();

	@Override
	public void visitarCancion(Cancion c) {
		if (c == null) {
			return;
		}

		double seg = c.getSegundosEscuchados();
		segundosTotales += seg;
		segundosCanciones += seg;

		int rep = c.getVecesReproducido();
		if (rep > maxReproducciones) {
			maxReproducciones = rep;
			cancionMasEscuchada = c;
		}

		int saltos = c.getVecesSaltado();
		if (saltos > maxSaltos) {
			maxSaltos = saltos;
			cancionMasSaltada = c;
		}

		if (rep > 0) {
			acumular(artistas, conteoArtistas, c.getArtista(), rep);
			acumular(generos, conteoGeneros, c.getGenero(), rep);
		}
	}

	@Override
	public void visitarEpPodcast(EpPodcast ep) {
		if (ep == null) {
			return;
		}
		double seg = ep.getSegundosEscuchados();
		segundosTotales += seg;
		segundosPodcasts += seg;
	}

	private void acumular(ArrayList<String> claves, ArrayList<Integer> valores, String clave, int cantidad) {
		if (clave == null || clave.trim().isEmpty()) {
			return;
		}
		int idx = claves.indexOf(clave);
		if (idx == -1) {
			claves.add(clave);
			valores.add(cantidad);
		} else {
			valores.set(idx, valores.get(idx) + cantidad);
		}
	}

	private String obtenerMayor(ArrayList<String> claves, ArrayList<Integer> valores) {
		if (claves.isEmpty()) {
			return "Sin datos";
		}
		int max = -1;
		String mejor = "Sin datos";
		for (int i = 0; i < claves.size(); i++) {
			if (valores.get(i) > max) {
				max = valores.get(i);
				mejor = claves.get(i);
			}
		}
		return mejor;
	}

	public double getMinutosTotales() {
		return segundosTotales / 60.0;
	}

	public double getMinutosCanciones() {
		return segundosCanciones / 60.0;
	}

	public double getMinutosPodcasts() {
		return segundosPodcasts / 60.0;
	}

	public String getCancionMasEscuchada() {
		return (cancionMasEscuchada != null) ? cancionMasEscuchada.getTitulo() + " (" + maxReproducciones + ")"
				: "Sin datos";
	}

	public String getCancionMasSaltada() {
		return (cancionMasSaltada != null) ? cancionMasSaltada.getTitulo() + " (" + maxSaltos + ")" : "Sin datos";
	}

	public String getArtistaMasEscuchado() {
		return obtenerMayor(artistas, conteoArtistas);
	}

	public String getGeneroFavorito() {
		return obtenerMayor(generos, conteoGeneros);
	}
}
