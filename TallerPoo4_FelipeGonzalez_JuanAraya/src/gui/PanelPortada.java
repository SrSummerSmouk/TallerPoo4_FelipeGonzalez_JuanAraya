package gui;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class PanelPortada extends JPanel {
	private BufferedImage imagenBufferedImage;

	// aqui ya no se que hago, no entiendo mucho de gui, asique aqui me ayudo mas
	// que nada...
	public PanelPortada() {
		setPreferredSize(new Dimension(200, 200));
		cargarImagen("portadas/default.png");
	}

	public void cargarImagen(String ruta) {
		imagenBufferedImage = null;
		try {
			File f = new File(ruta);
			if (f.exists()) {
				imagenBufferedImage = ImageIO.read(f);
			}
		} catch (Exception e) {
		}

		if (imagenBufferedImage == null) {
			try {
				File def = new File("portadas/default.png");
				if (def.exists()) {
					imagenBufferedImage = ImageIO.read(def);
				}
			} catch (Exception e) {
			}
		}
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (imagenBufferedImage != null) {
			g.drawImage(imagenBufferedImage, 0, 0, getWidth(), getHeight(), this);
		} else {
			g.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
			g.drawString("Sin portada", 65, getHeight() / 2);
		}
	}
}
