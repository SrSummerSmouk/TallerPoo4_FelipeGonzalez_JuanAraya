package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import dominio.Cancion;
import dominio.Playlist;
import logica.Sistema;

public class PanelPlaylist extends JPanel{
	private JTextField txtNombre = new JTextField(15);
	private DefaultListModel<Playlist> modPlay = new DefaultListModel<>();
	private JList<Playlist> listaPlay = new JList<>(modPlay);
	private DefaultListModel<Cancion> modCanc = new DefaultListModel<>();
	private JList<Cancion> listaCanc = new JList<>(modCanc);

	public PanelPlaylist() {
		setLayout(new BorderLayout(5, 5));

		JPanel arriba = new JPanel(new FlowLayout());
		arriba.add(new JLabel("Nombre:"));
		arriba.add(txtNombre);
		JButton btnCrear = new JButton("Crear Playlist");
		btnCrear.addActionListener(e -> {
			if (Sistema.getInstancia().crearPlaylist(txtNombre.getText()) != null) {
				txtNombre.setText("");
				refrescar();
			} else {
				JOptionPane.showMessageDialog(this, "Nombre inválido.");
			}
		});
		arriba.add(btnCrear);
		add(arriba, BorderLayout.NORTH);

		JPanel centro = new JPanel(new GridLayout(1, 2, 5, 5));
		listaPlay.addListSelectionListener(e -> mostrarCanciones());
		centro.add(new JScrollPane(listaPlay));
		centro.add(new JScrollPane(listaCanc));
		add(centro, BorderLayout.CENTER);

		JButton btnPlay = new JButton("Reproducir Playlist");
		btnPlay.addActionListener(e -> {
			Playlist p = listaPlay.getSelectedValue();
			if (p != null && !p.getCanciones().isEmpty()) {
				Sistema.getInstancia().reproducirPlaylist(p);
			} else {
				JOptionPane.showMessageDialog(this, "Selecciona una playlist con canciones.");
			}
		});
		add(btnPlay, BorderLayout.SOUTH);

		refrescar();
	}

	public void refrescar() {
		modPlay.clear();
		for (Playlist p : Sistema.getInstancia().getPlaylists()) {
			modPlay.addElement(p);
		}
		mostrarCanciones();
	}

	private void mostrarCanciones() {
		modCanc.clear();
		Playlist p = listaPlay.getSelectedValue();
		if (p != null) {
			for (Cancion c : p.getCanciones()) {
				modCanc.addElement(c);
			}
		}
	}

}
