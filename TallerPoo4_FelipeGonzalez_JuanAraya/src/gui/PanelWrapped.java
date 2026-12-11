package gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import logica.Sistema;
import patrones.EstadisticaVisitor;

public class PanelWrapped extends JPanel {
	private JLabel lblMin = new JLabel();
	private JLabel lblTop = new JLabel();
	private JLabel lblSaltada = new JLabel();
	private JLabel lblArtista = new JLabel();
	private JLabel lblGenero = new JLabel();

	public PanelWrapped() {
		setLayout(new BorderLayout(10, 10));

		JPanel centro = new JPanel(new GridLayout(5, 1));
		centro.add(lblMin);
		centro.add(lblTop);
		centro.add(lblSaltada);
		centro.add(lblArtista);
		centro.add(lblGenero);
		add(centro, BorderLayout.CENTER);

		JButton btn = new JButton("Actualizar");
		btn.addActionListener(e -> actualizar());
		add(btn, BorderLayout.SOUTH);

		actualizar();
	}

	public void actualizar() {
		EstadisticaVisitor v = Sistema.getInstancia().generarWrapped();
		lblMin.setText("Minutos reproducidos: " + Math.round(v.getMinutosTotales() * 100.0) / 100.0);
		lblTop.setText("Canción más escuchada: " + v.getCancionMasEscuchada());
		lblSaltada.setText("Canción más saltada: " + v.getCancionMasSaltada());
		lblArtista.setText("Artista más escuchado: " + v.getArtistaMasEscuchado());
		lblGenero.setText("Género favorito: " + v.getGeneroFavorito());
	}
}
