package patrones;

import dominio.Audio;
import dominio.Cancion;
import dominio.EpPodcast;

public class AudioFactory {

    public static Audio crearAudio(String linea) throws IllegalArgumentException {
        if (linea == null || linea.trim().isEmpty()) {
            throw new IllegalArgumentException("Línea vacía.");
        }

        String[] partes = linea.split(";");
        if (partes.length < 6) {
            throw new IllegalArgumentException("Formato incompleto en línea: " + linea);
        }

        String tipo = partes[0].trim().toLowerCase();
        String rutaSonido = partes[4].trim();
        String rutaPortada = partes[5].trim();

        if (tipo.equals("cancion")) {
            String titulo = partes[1].trim();
            String artista = partes[2].trim();
            String genero = partes[3].trim();
            return new Cancion(titulo, artista, genero, rutaSonido, rutaPortada);
        } else if (tipo.equals("podcast")) {
            String tituloEpisodio = partes[1].trim();
            String nombrePodcast = partes[2].trim();
            int numeroEpisodio;
            try {
                numeroEpisodio = Integer.parseInt(partes[3].trim());
            } catch (NumberFormatException e) {
                numeroEpisodio = 1;
            }
            return new EpPodcast(tituloEpisodio, nombrePodcast, numeroEpisodio, rutaSonido, rutaPortada);
        } else {
            throw new IllegalArgumentException("Tipo de audio desconocido: " + tipo);
        }
    }
}
