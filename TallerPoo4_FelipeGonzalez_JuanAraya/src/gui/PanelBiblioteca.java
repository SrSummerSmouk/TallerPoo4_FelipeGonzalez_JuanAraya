package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import dominio.Audio;
import dominio.Playlist;
import logica.Sistema;

public class PanelBiblioteca extends JPanel {
	private JTextField txtBuscar = new JTextField(18);
	private DefaultListModel<Audio> modelo = new DefaultListModel<>();
	private JList<Audio> lista = new JList<>(modelo);

	public PanelBiblioteca() {
		setLayout(new BorderLayout(5, 5));

		JPanel arriba = new JPanel(new FlowLayout());
		arriba.add(new JLabel("Buscar:"));
		arriba.add(txtBuscar);
		JButton btnBuscar = new JButton("Filtrar");
		btnBuscar.addActionListener(e -> cargar(txtBuscar.getText()));
		arriba.add(btnBuscar);
		add(arriba, BorderLayout.NORTH);

		add(new JScrollPane(lista), BorderLayout.CENTER);

		JPanel abajo = new JPanel(new FlowLayout());
		JButton btnPlay = new JButton("Reproducir");
		btnPlay.addActionListener(e -> {
			Audio sel = lista.getSelectedValue();
			if (sel != null)
				Sistema.getInstancia().reproducirDesdeBiblioteca(sel);
			else
				JOptionPane.showMessageDialog(this, "Selecciona un audio.");
		});

		JButton btnAdd = new JButton("Agregar a Playlist");
		btnAdd.addActionListener(e -> agregarAPlaylist());
		abajo.add(btnPlay);
		abajo.add(btnAdd);
		add(abajo, BorderLayout.SOUTH);

		cargar("");
	}

	public void cargar(String filtro) {
		modelo.clear();
		for (Audio a : Sistema.getInstancia().buscarBiblioteca(filtro)) {
			modelo.addElement(a);
		}
	}

	private void agregarAPlaylist() {
		Audio sel = lista.getSelectedValue();
		if (sel == null) {
			JOptionPane.showMessageDialog(this, "Selecciona una canción.");
			return;
		}
		ArrayList<Playlist> pls = Sistema.getInstancia().getPlaylists();
		if (pls.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Crea una playlist primero.");
			return;
		}
		Playlist p = (Playlist) JOptionPane.showInputDialog(this, "Elige playlist:", "Playlist",
				JOptionPane.QUESTION_MESSAGE, null, pls.toArray(), pls.get(0));
		if (p != null) {
			if (Sistema.getInstancia().agregarCancionAPlaylist(p, sel)) {
				JOptionPane.showMessageDialog(this, "Agregada a " + p.getNombre());
			} else {
				JOptionPane.showMessageDialog(this, "No se pueden agregar podcasts a playlists.");
			}
		}
	}
}
