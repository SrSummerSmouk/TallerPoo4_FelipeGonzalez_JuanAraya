package gui;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

/**
 * Panel encargado de cargar y dibujar la imagen de portada del audio actual.
 * Utiliza una imagen por defecto si la ruta indicada no existe.
 */
public class PanelPortada extends JPanel {
	private BufferedImage imagenBufferedImage;

	/**
	 * Inicializa el panel con tamaño fijo y carga la portada por defecto.
	 */
	public PanelPortada() {
		setPreferredSize(new Dimension(200, 200));
		cargarImagen("portadas/default.png");
	}

	/**
	 * Carga la imagen desde disco o recurre a portadas/default.png si falla.
	 *
	 * @param ruta Ruta relativa de la imagen.
	 */
	public void cargarImagen(String ruta) {
		imagenBufferedImage = null;
		try {
			if (ruta != null) {
				File f = new File(ruta);
				if (f.exists()) {
					imagenBufferedImage = ImageIO.read(f);
				}
			}
		} catch (Exception e) {
			imagenBufferedImage = null;
		}

		if (imagenBufferedImage == null) {
			try {
				File def = new File("portadas/default.png");
				if (def.exists()) {
					imagenBufferedImage = ImageIO.read(def);
				}
			} catch (Exception e) {
				imagenBufferedImage = null;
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
