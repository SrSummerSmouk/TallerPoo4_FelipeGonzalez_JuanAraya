package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import logica.Sistema;
import patrones.EstrategiaEcualizador;

public class PanelEcualizador extends JPanel {
	private JComboBox<String> comboPresets = new JComboBox<>();
	private JSlider sGraves = new JSlider(JSlider.VERTICAL, 0, 25, 10);
	private JSlider sMedios = new JSlider(JSlider.VERTICAL, 0, 25, 10);
	private JSlider sAgudos = new JSlider(JSlider.VERTICAL, 0, 25, 10);
	private JLabel lblInfo = new JLabel();

	public PanelEcualizador() {
		setLayout(new BorderLayout(10, 10));

		JPanel arriba = new JPanel(new FlowLayout());
		arriba.add(new JLabel("Preset:"));
		for (EstrategiaEcualizador p : Sistema.getInstancia().getPresets()) {
			comboPresets.addItem(p.getNombrePreset());
		}
		comboPresets.addActionListener(e -> {
			Sistema.getInstancia().cambiarPreset(comboPresets.getSelectedIndex());
			actualizarSliders();
		});
		arriba.add(comboPresets);
		add(arriba, BorderLayout.NORTH);

		sGraves.setEnabled(false);
		sMedios.setEnabled(false);
		sAgudos.setEnabled(false);

		JPanel centro = new JPanel(new GridLayout(1, 3));
		centro.add(crearColumna("Graves", sGraves));
		centro.add(crearColumna("Medios", sMedios));
		centro.add(crearColumna("Agudos", sAgudos));
		add(centro, BorderLayout.CENTER);
		add(lblInfo, BorderLayout.SOUTH);

		actualizarSliders();
	}

	private JPanel crearColumna(String titulo, JSlider s) {
		JPanel p = new JPanel(new BorderLayout());
		p.add(new JLabel(titulo), BorderLayout.NORTH);
		p.add(s, BorderLayout.CENTER);
		return p;
	}

	private void actualizarSliders() {
		EstrategiaEcualizador p = Sistema.getInstancia().getPresetActual();
		if (p == null)
			return;
		sGraves.setValue((int) (p.getGraves() * 10));
		sMedios.setValue((int) (p.getMedios() * 10));
		sAgudos.setValue((int) (p.getAgudos() * 10));
		lblInfo.setText("Graves: " + p.getGraves() + " | Medios: " + p.getMedios() + " | Agudos: " + p.getAgudos());
	}
}
