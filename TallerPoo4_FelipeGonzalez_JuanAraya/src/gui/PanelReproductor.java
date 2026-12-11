package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.Timer;
import dominio.Audio;
import logica.Sistema;

public class PanelReproductor extends JPanel {
	private PanelPortada panelPortada = new PanelPortada();
	private PanelVisualizador panelVisualizador = new PanelVisualizador();
	private JLabel lblTitulo = new JLabel("Sin audio");
	private JLabel lblSubtitulo = new JLabel("---");
	private JLabel lblTiempo = new JLabel("0:00 / 0:00");
	private JProgressBar barra = new JProgressBar(0, 100);
	private JButton btnPlay = new JButton("Pausar / Reanudar");
	private JComboBox<String> comboModo = new JComboBox<>(new String[] { "Normal", "Aleatorio", "Según duración" });
	private Audio ultimoAudio;

	public PanelReproductor() {
		setLayout(new BorderLayout(10, 10));

		JPanel arriba = new JPanel(new GridLayout(2, 1));
		arriba.add(lblTitulo);
		arriba.add(lblSubtitulo);
		add(arriba, BorderLayout.NORTH);

		JPanel centro = new JPanel(new FlowLayout());
		centro.add(panelPortada);
		centro.add(panelVisualizador);
		add(centro, BorderLayout.CENTER);

		JPanel abajo = new JPanel(new GridLayout(3, 1));

		JPanel pBarra = new JPanel(new BorderLayout(5, 5));
		pBarra.add(barra, BorderLayout.CENTER);
		pBarra.add(lblTiempo, BorderLayout.EAST);

		JPanel pBotones = new JPanel(new FlowLayout());
		JButton btnAnt = new JButton("<< Anterior");
		JButton btnSig = new JButton("Siguiente >>");
		btnAnt.addActionListener(e -> Sistema.getInstancia().anterior());
		btnPlay.addActionListener(e -> Sistema.getInstancia().pausarOReanudar());
		btnSig.addActionListener(e -> Sistema.getInstancia().siguiente(true));
		pBotones.add(btnAnt);
		pBotones.add(btnPlay);
		pBotones.add(btnSig);

		JPanel pModo = new JPanel(new FlowLayout());
		pModo.add(new JLabel("Modo:"));
		comboModo.addActionListener(
				e -> Sistema.getInstancia().cambiarModoReproduccion((String) comboModo.getSelectedItem()));
		pModo.add(comboModo);

		abajo.add(pBarra);
		abajo.add(pBotones);
		abajo.add(pModo);
		add(abajo, BorderLayout.SOUTH);

		Timer timer = new Timer(50, e -> actualizar());
		timer.start();
	}

	private void actualizar() {
		Sistema sis = Sistema.getInstancia();
		sis.verificarFinAudio();

		Audio actual = sis.getAudioActual();
		if (actual != ultimoAudio) {
			ultimoAudio = actual;
			panelVisualizador.reiniciar();
			if (actual != null) {
				lblTitulo.setText(actual.getTitulo());
				lblSubtitulo.setText(actual.getDetalleSubtitulo());
				panelPortada.cargarImagen(actual.getRutaPortada());
			} else {
				lblTitulo.setText("Sin audio");
				lblSubtitulo.setText("---");
				panelPortada.cargarImagen("portadas/default.png");
			}
		}

		int pos = sis.getPosicionSegundos();
		int dur = sis.getDuracionSegundosActual();
		if (dur > 0) {
			barra.setMaximum(dur);
			barra.setValue(pos);
		} else {
			barra.setValue(0);
		}
		lblTiempo.setText((pos / 60) + ":" + (pos % 60 < 10 ? "0" : "") + (pos % 60) + " / " + (dur / 60) + ":"
				+ (dur % 60 < 10 ? "0" : "") + (dur % 60));

		if (sis.estaReproduciendo()) {
			btnPlay.setText("Pausar");
			panelVisualizador.agregarMuestra(sis.obtenerDecibelesActuales());
		} else {
			btnPlay.setText("Reanudar");
		}
	}
}
