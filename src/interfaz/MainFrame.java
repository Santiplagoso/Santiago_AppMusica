package interfaz;

import entidades.Artista;
import entidades.Cancion;
import reproductor.ReproductorAudio;
import javax.swing.*;
import javax.swing.tree.*;
import java.awt.*;
import java.util.*;

public class MainFrame extends JFrame {
    private java.util.List<Artista> artistas = new ArrayList<>();
    private DefaultMutableTreeNode nodoRaiz;
    private JTree arbol;
    private JLabel lblImagen;
    private JButton btnReproducir;

    public MainFrame() {
        initComponents();
        cargarDatosManual();
    }

    private void initComponents() {
        setTitle("Colección de Música Vallenata");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JToolBar toolbar = new JToolBar();
        btnReproducir = new JButton("Reproducir Canción");
        toolbar.add(btnReproducir);

        nodoRaiz = new DefaultMutableTreeNode("Artistas");
        arbol = new JTree(nodoRaiz);
        JScrollPane scrollArbol = new JScrollPane(arbol);

        lblImagen = new JLabel("Selecciona un artista", JLabel.CENTER);
        lblImagen.setPreferredSize(new Dimension(400, 300));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollArbol, lblImagen);
        splitPane.setDividerLocation(300);

        setLayout(new BorderLayout());
        add(toolbar, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);

        arbol.addTreeSelectionListener(e -> mostrarImagenSeleccionada());
        btnReproducir.addActionListener(e -> reproducirCancion());
    }

    private void cargarDatosManual() {
        artistas.clear();
        
        // Artista 1: Diomedes Díaz
        Artista diomedes = new Artista();
        diomedes.setNombre("Diomedes Díaz");
        diomedes.setTipo("Solista");
        diomedes.setPais("Colombia");
        
        java.util.List<Cancion> cancionesDiomedes = new ArrayList<>();
        
        Cancion cancion1 = new Cancion();
        cancion1.setTitulo("Tu eres la reina");
        cancion1.setDuracion("4:35");
        cancionesDiomedes.add(cancion1);
        
        Cancion cancion2 = new Cancion();
        cancion2.setTitulo("Bonita");
        cancion2.setDuracion("4:15");
        cancionesDiomedes.add(cancion2);
        
        Cancion cancion3 = new Cancion();
        cancion3.setTitulo("Los Recuerdos de Ella");
        cancion3.setDuracion("3:50");
        cancionesDiomedes.add(cancion3);
        
        diomedes.setCanciones(cancionesDiomedes);
        artistas.add(diomedes);
        
        // Artista 2: Carlos Vives
        Artista carlos = new Artista();
        carlos.setNombre("Carlos Vives");
        carlos.setTipo("Solista");
        carlos.setPais("Colombia");
        
        java.util.List<Cancion> cancionesCarlos = new ArrayList<>();
        
        Cancion cancion4 = new Cancion();
        cancion4.setTitulo("La Gota Fría");
        cancion4.setDuracion("3:35");
        cancionesCarlos.add(cancion4);
        
        Cancion cancion5 = new Cancion();
        cancion5.setTitulo("Pa Mayte");
        cancion5.setDuracion("4:08");
        cancionesCarlos.add(cancion5);
        
        carlos.setCanciones(cancionesCarlos);
        artistas.add(carlos);
        
        // Artista 3: Jorge Celedón
        Artista jorge = new Artista();
        jorge.setNombre("Jorge Celedón");
        jorge.setTipo("Solista");
        jorge.setPais("Colombia");
        
        java.util.List<Cancion> cancionesJorge = new ArrayList<>();
        
        Cancion cancion6 = new Cancion();
        cancion6.setTitulo("Ay Hombe");
        cancion6.setDuracion("4:20");
        cancionesJorge.add(cancion6);
        
        Cancion cancion7 = new Cancion();
        cancion7.setTitulo("Parranda en el Cafetal");
        cancion7.setDuracion("3:55");
        cancionesJorge.add(cancion7);
        
        jorge.setCanciones(cancionesJorge);
        artistas.add(jorge);
        
        // Llenar el árbol
        for (Artista artista : artistas) {
            DefaultMutableTreeNode nodoArtista = new DefaultMutableTreeNode(artista.getNombre());
            if (artista.getCanciones() != null) {
                for (Cancion cancion : artista.getCanciones()) {
                    nodoArtista.add(new DefaultMutableTreeNode(cancion.getTitulo()));
                }
            }
            nodoRaiz.add(nodoArtista);
        }
        ((DefaultTreeModel) arbol.getModel()).reload();
    }

    private void mostrarImagenSeleccionada() {
        DefaultMutableTreeNode nodo = (DefaultMutableTreeNode) arbol.getLastSelectedPathComponent();
        if (nodo != null) {
            String nombreArtista = obtenerArtista(nodo);
            if (!nombreArtista.isEmpty()) {
                String rutaImagen = "imagenes/" + nombreArtista.replace(" ", "_") + ".jpg";
                java.io.File archivoImagen = new java.io.File(rutaImagen);
                
                if (archivoImagen.exists()) {
                    ImageIcon iconoOriginal = new ImageIcon(rutaImagen);
                    Image imagenRedimensionada = iconoOriginal.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
                    lblImagen.setIcon(new ImageIcon(imagenRedimensionada));
                    lblImagen.setText("");
                } else {
                    lblImagen.setIcon(null);
                    lblImagen.setText("Imagen no disponible: " + nombreArtista);
                }
            }
        }
    }

    private void reproducirCancion() {
        DefaultMutableTreeNode nodo = (DefaultMutableTreeNode) arbol.getLastSelectedPathComponent();
        if (nodo != null) {
            String nombreCancion = obtenerCancion(nodo);
            if (!nombreCancion.isEmpty()) {
                String rutaCancion = "canciones/" + nombreCancion.replace(" ", "_") + ".mp3";
                java.io.File archivo = new java.io.File(rutaCancion);
                
                if (archivo.exists()) {
                    ReproductorAudio.reproducir(rutaCancion);
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "❌ Archivo no encontrado: " + rutaCancion + "\n" +
                        "Asegúrate de que el archivo MP3 existe en la carpeta 'canciones/'");
                }
            }
        }
    }

    private String obtenerArtista(DefaultMutableTreeNode nodo) {
        while (nodo != null) {
            if (nodo.getParent() == nodoRaiz) {
                return nodo.toString();
            }
            nodo = (DefaultMutableTreeNode) nodo.getParent();
        }
        return "";
    }

    private String obtenerCancion(DefaultMutableTreeNode nodo) {
        if (nodo != null && nodo.getParent() != nodoRaiz && nodo.getParent() != null) {
            return nodo.toString();
        }
        return "";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}