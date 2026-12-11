# TallerPoo4_FelipeGonzalez_JuanAraya

Taller 4 de POO - UCN - Semestre 2 - Año 2026

**SPOOtify**: Reproductor local de música y podcasts en Java con interfaz gráfica (Swing), soporte para playlists con modos de reproducción, ecualizador de 3 bandas en tiempo real, visualizador de decibeles (dB) y sección de estadísticas estilo *Wrapped*.

## Integrantes:

* Felipe González Zuleta | 21.776.516-1 | github username: `SrSummerSmouk` | Carrera: Ingeniería en Tecnologías de la Información
* Juan Araya Larraguibel | 21.566.260-8 | github username: `JuanIgnacioArayaLarraguibel` | Carrera: Ingeniería en Tecnologías de la Información

## Estructura del proyecto

* `src/dominio/`: Clases del modelo (`Audio`, `Cancion`, `EpPodcast`, `Podcast`, `Playlist`).
* `src/logica/`: `Main` (carga inicial y arranque de la aplicación) y `Sistema` (gestión central del reproductor, playlists, ecualizador y estadísticas mediante **Singleton**).
* `src/patrones/`:
  * **Factory**: `AudioFactory` para instanciar canciones y episodios desde `biblioteca.txt`.
  * **Strategy**: `ModoReproduccion` (`ModoNormal`, `ModoAleatorio`, `ModoDuracion`) y `EstrategiaEcualizador` (`EcualizadorBandas` con los 8 presets).
  * **Visitor**: `AudioVisitor` y `EstadisticaVisitor` para calcular las métricas del *Wrapped*.
* `src/gui/`: Ventana principal (`VentanaPrincipal`) y paneles (`PanelReproductor`, `PanelBiblioteca`, `PanelPlaylist`, `PanelEcualizador`, `PanelWrapped`, `PanelPortada`, `PanelVisualizador`).
* `Diagrama de Clases.pdf`: Diagrama UML del proyecto en la raíz del repositorio.

## Archivos de datos

* `biblioteca.txt`: Contiene las canciones y episodios de podcast separados por `;` (`cancion;titulo;artista;genero;rutaSonido;rutaPortada` y `podcast;tituloEpisodio;nombrePodcast;numeroEpisodio;rutaSonido;rutaPortada`). Las líneas inválidas se omiten sin detener el programa.
* `sonidos/`: Archivos de audio `.wav` (PCM 16 bits, de dominio público / sin copyright).
* `portadas/`: Imágenes `.png` / `.jpg` de portada y una imagen `default.png` de respaldo.

## Instrucciones de ejecución:

Clonar el repositorio:

```bash
git clone [https://github.com/SrSummerSmouk/TallerPoo4_FelipeGonzalez_JuanAraya.git](https://github.com/SrSummerSmouk/TallerPoo4_FelipeGonzalez_JuanAraya.git)
cd TallerPoo4_FelipeGonzalez_JuanAraya
