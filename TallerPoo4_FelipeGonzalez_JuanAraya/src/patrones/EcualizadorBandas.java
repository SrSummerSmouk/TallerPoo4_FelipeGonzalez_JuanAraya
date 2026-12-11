package patrones;

import javax.sound.sampled.AudioFormat;

/**
 * Estrategia de ecualización por tres bandas
 */
public class EcualizadorBandas implements EstrategiaEcualizador {
	private String nombrePreset;
	private double multGraves;
	private double multMedios;
	private double multAgudos;

	/**
	 * Crea un preset de ecualización con multiplicadores para cada banda
	 *
	 * @param nombrePreset Nombre identificador del preset.
	 * @param multGraves   Factor multiplicador para frecuencias graves.
	 * @param multMedios   Factor multiplicador para frecuencias medias.
	 * @param multAgudos   Factor multiplicador para frecuencias agudas.
	 */
	public EcualizadorBandas(String nombrePreset, double multGraves, double multMedios, double multAgudos) {
		this.nombrePreset = nombrePreset;
		this.multGraves = multGraves;
		this.multMedios = multMedios;
		this.multAgudos = multAgudos;
	}

	@Override
	public byte[] procesarAudio(byte[] datosOriginales, AudioFormat formato) {
		if (datosOriginales == null || formato == null) {
			return datosOriginales;
		}
		if (formato.getSampleSizeInBits() != 16 || formato.isBigEndian()
				|| formato.getChannels() <= 0 || formato.getSampleRate() <= 0) {
			return datosOriginales.clone();
		}

		byte[] resultado = new byte[datosOriginales.length];
		float fs = formato.getSampleRate();
		int canales = formato.getChannels();

		double kFuerte = 1.0 - Math.exp(-2.0 * Math.PI * 250.0 / fs);
		double kLeve = 1.0 - Math.exp(-2.0 * Math.PI * 4000.0 / fs);

		double[] suaveFuerte = new double[canales];
		double[] suaveLeve = new double[canales];

		int canalActual = 0;
		for (int i = 0; i + 1 < datosOriginales.length; i += 2) {
			short muestra = (short) ((datosOriginales[i + 1] << 8) | (datosOriginales[i] & 0xFF));
			double x = muestra;

			suaveFuerte[canalActual] += kFuerte * (x - suaveFuerte[canalActual]);
			suaveLeve[canalActual] += kLeve * (x - suaveLeve[canalActual]);

			double graves = suaveFuerte[canalActual];
			double agudos = x - suaveLeve[canalActual];
			double medios = x - graves - agudos;

			double y = graves * multGraves + medios * multMedios + agudos * multAgudos;

			if (y > 32767.0) y = 32767.0;
			if (y < -32768.0) y = -32768.0;

			short muestraFinal = (short) Math.round(y);
			resultado[i] = (byte) (muestraFinal & 0xFF);
			resultado[i + 1] = (byte) ((muestraFinal >> 8) & 0xFF);

			canalActual = (canalActual + 1) % canales;
		}
		return resultado;
	}

	@Override
	public String getNombrePreset() { 
		return nombrePreset; 
		}
	
	@Override
	public double getGraves() { 
		return multGraves; 
		}
	
	@Override
	public double getMedios() {
		return multMedios; 
		}
	
	@Override
	public double getAgudos() { 
		return multAgudos; 
		}
}