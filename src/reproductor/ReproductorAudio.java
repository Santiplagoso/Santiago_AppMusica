package reproductor;

import javazoom.jl.player.Player;
import java.io.*;
import javax.swing.*;

public class ReproductorAudio {
    private static Player reproductor;
    
    public static void detener() {
        if (reproductor != null) {
            reproductor.close();
            reproductor = null;
        }
    }
    
    public static void reproducir(String nombreArchivo) {
        detener();
        try {
            FileInputStream fis = new FileInputStream(nombreArchivo);
            BufferedInputStream bis = new BufferedInputStream(fis);
            reproductor = new Player(bis);
            
            new Thread() {
                public void run() {
                    try {
                        reproductor.play();
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Error reproduciendo: " + e.getMessage());
                    }
                }
            }.start();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo cargar: " + e.getMessage());
        }
    }
}