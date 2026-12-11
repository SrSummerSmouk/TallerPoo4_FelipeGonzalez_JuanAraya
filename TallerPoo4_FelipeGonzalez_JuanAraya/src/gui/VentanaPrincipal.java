package gui;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;

public class VentanaPrincipal extends JFrame {
	public VentanaPrincipal() {
		setTitle("SPOOtify");
		setSize(750, 500);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		JTabbedPane tabs = new JTabbedPane();
		PanelReproductor pRep = new PanelReproductor();
		PanelBiblioteca pBib = new PanelBiblioteca();
		PanelPlaylist pPlay = new PanelPlaylist();
		PanelEcualizador pEq = new PanelEcualizador();
		PanelWrapped pWrap = new PanelWrapped();

		tabs.addTab("Reproductor", pRep);
		tabs.addTab("Biblioteca", pBib);
		tabs.addTab("Playlists", pPlay);
		tabs.addTab("Ecualizador", pEq);
		tabs.addTab("Wrapped", pWrap);

		tabs.addChangeListener(e -> {
			pPlay.refrescar();
			pWrap.actualizar();
		});

		add(tabs);
	}
}
