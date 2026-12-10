package patrones;

import dominio.Cancion;
import dominio.EpPodcast;

public interface AudioVisitor {
	void visitarCancion(Cancion cancion);
	void visitarEpPodcast(EpPodcast episodio);

}
