package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.ArrayList;
import javax.swing.JPanel;

public class PanelVisualizador extends JPanel {
	private ArrayList<Double> historial = new ArrayList<>();
	private int maxPuntos = 100;

	public PanelVisualizador() {
		setPreferredSize(new Dimension(350, 200));
	}

	public void agregarMuestra(double db) {
		historial.add(db);
		if (historial.size() > maxPuntos) {
			historial.remove(0);
		}
		repaint();
	}

	public void reiniciar() {
		historial.clear();
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		int w = getWidth();
		int h = getHeight();

		g.setColor(Color.BLACK);
		g.drawRect(0, 0, w - 1, h - 1);
		g.drawString("0 dB", 5, 15);
		g.drawString("-60 dB", 5, h - 5);

		if (historial.size() < 2)
			return;

		g.setColor(Color.BLUE);
		int n = historial.size();
		int[] xs = new int[n];
		int[] ys = new int[n];

		for (int i = 0; i < n; i++) {
			double db = historial.get(i);
			xs[i] = (i * w) / (maxPuntos - 1);
			double norm = (db + 60.0) / 60.0;
			ys[i] = h - (int) (norm * (h - 20)) - 10;
		}
		g.drawPolyline(xs, ys, n);
	}
}
