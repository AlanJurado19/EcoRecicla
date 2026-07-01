package interfaz;

import negocio.GestorRecicladores;
import negocio.GestorContenedores;
import negocio.GestorRecolecciones;
import negocio.GestorRecompensas;
import negocio.GestorCanjes;

import javax.swing.*;

// Ventana principal de la aplicacion EcoRecicla.
// Organiza los 4 modulos del sistema en pestanas (JTabbedPane),
// uno por cada integrante del equipo.
public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        GestorRecicladores gestorRecicladores = new GestorRecicladores();
        GestorContenedores gestorContenedores = new GestorContenedores();
        GestorRecolecciones gestorRecolecciones = new GestorRecolecciones();
        GestorRecompensas gestorRecompensas = new GestorRecompensas();
        GestorCanjes gestorCanjes = new GestorCanjes();

        setTitle("EcoRecicla - Sistema de Gestion de Reciclaje Comunitario");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Recicladores", new PanelRecicladores(gestorRecicladores));
        tabs.addTab("Contenedores", new PanelContenedores(gestorContenedores));
        tabs.addTab("Recolecciones", new PanelRecolecciones(gestorRecolecciones, gestorRecicladores, gestorContenedores));
        tabs.addTab("Recompensas y Canjes", new PanelRecompensasCanjes(gestorRecompensas, gestorCanjes, gestorRecicladores));

        add(tabs);
    }
}
