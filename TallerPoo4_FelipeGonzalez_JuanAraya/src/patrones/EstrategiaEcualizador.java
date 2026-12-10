package patrones;

import javax.sound.sampled.AudioFormat;

public interface EstrategiaEcualizador {
    byte[] procesarAudio(byte[] datosOriginales, AudioFormat formato);
    String getNombrePreset();
    double getGraves();
    double getMedios();
    double getAgudos();
}
