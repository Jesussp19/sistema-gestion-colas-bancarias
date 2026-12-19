/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TicketVentanilla;

import com.sun.jna.NativeLibrary;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import uk.co.caprica.vlcj.player.component.EmbeddedMediaPlayerComponent;

/**
 *
 * @author Carolina
 */
public class Reproductor {
   private EmbeddedMediaPlayerComponent mediaPlayerComponent;

    public void reproducir(JPanel contenedor, String rutaVideo) {
        NativeLibrary.addSearchPath("libvlc", "C:\\Program Files\\VideoLAN\\VLC");

        mediaPlayerComponent = new EmbeddedMediaPlayerComponent();

        contenedor.removeAll(); 
        contenedor.setLayout(new BorderLayout()); 
        contenedor.add(mediaPlayerComponent, BorderLayout.CENTER);
        contenedor.revalidate(); 
        contenedor.repaint();

        mediaPlayerComponent.mediaPlayer().media().play(rutaVideo);
        mediaPlayerComponent.mediaPlayer().controls().setRepeat(true);

    }
}
