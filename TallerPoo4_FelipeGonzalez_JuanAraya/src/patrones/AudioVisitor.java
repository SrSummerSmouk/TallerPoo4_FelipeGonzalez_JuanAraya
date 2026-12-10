package patrones;

public interface AudioVisitor {
	void visitarCancion(Cancion cancion);
	void visitarEpPodcast(EpPodcast episodio);

}
