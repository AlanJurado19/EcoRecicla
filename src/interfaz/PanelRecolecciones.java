package interfaz;

import negocio.GestorRecolecciones;
import negocio.GestorRecicladores;
import negocio.GestorContenedores;
import negocio.CapacidadExcedidaException;
import modelo.Reciclador;
import modelo.Contenedor;
import modelo.Recoleccion;
import modelo.TipoMaterial;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Panel de la interfaz grafica para el modulo de Recolecciones.
// Registra la entrega de material, calcula los puntos y muestra
// el mensaje de error si el contenedor no tiene capacidad.
public class PanelRecolecciones extends JPanel {
    private GestorRecolecciones gestor;
    private GestorRecicladores gestorRecicladores;
    private GestorContenedores gestorContenedores;
    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private JComboBox<Reciclador> comboReciclador;
    private JComboBox<Contenedor> comboContenedor;
    private JComboBox<TipoMaterial> comboTipo;
    private JTextField txtKilogramos;

    public PanelRecolecciones(GestorRecolecciones gestor, GestorRecicladores gestorRecicladores,
                               GestorContenedores gestorContenedores) {
        this.gestor = gestor;
        this.gestorRecicladores = gestorRecicladores;
        this.gestorContenedores = gestorContenedores;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 5, 5));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Registrar Recoleccion"));

        panelFormulario.add(new JLabel("Reciclador:"));
        comboReciclador = new JComboBox<>();
        panelFormulario.add(comboReciclador);

        panelFormulario.add(new JLabel("Contenedor:"));
        comboContenedor = new JComboBox<>();
        panelFormulario.add(comboContenedor);

        panelFormulario.add(new JLabel("Tipo de material:"));
        comboTipo = new JComboBox<>(TipoMaterial.values());
        panelFormulario.add(comboTipo);

        panelFormulario.add(new JLabel("Kilogramos:"));
        txtKilogramos = new JTextField();
        panelFormulario.add(txtKilogramos);

        JButton btnActualizarListas = new JButton("Actualizar Listas");
        panelFormulario.add(btnActualizarListas);

        JButton btnRegistrar = new JButton("Registrar Recoleccion");
        panelFormulario.add(btnRegistrar);

        modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Reciclador", "Contenedor", "Tipo", "Kg", "Puntos"}, 0);
        tabla = new JTable(modeloTabla);

        add(panelFormulario, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnActualizarListas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actualizarListas();
            }
        });

        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registrar(e);
            }
        });

        actualizarListas();
    }

    private void actualizarListas() {
        comboReciclador.removeAllItems();
        for (Reciclador r : gestorRecicladores.listar()) {
            comboReciclador.addItem(r);
        }
        comboContenedor.removeAllItems();
        for (Contenedor c : gestorContenedores.listar()) {
            comboContenedor.addItem(c);
        }
    }

    private void registrar(ActionEvent e) {
        Reciclador reciclador = (Reciclador) comboReciclador.getSelectedItem();
        Contenedor contenedor = (Contenedor) comboContenedor.getSelectedItem();
        TipoMaterial tipo = (TipoMaterial) comboTipo.getSelectedItem();
        String kgTexto = txtKilogramos.getText().trim();

        if (reciclador == null || contenedor == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe registrar al menos un reciclador y un contenedor primero",
                    "Error de validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (kgTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese los kilogramos",
                    "Error de validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double kg;
        try {
            kg = Double.parseDouble(kgTexto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Los kilogramos deben ser un numero valido",
                    "Error de validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Recoleccion r = gestor.registrar(reciclador, contenedor, tipo, kg);
            modeloTabla.addRow(new Object[]{r.getId(), reciclador.getNombre(),
                    contenedor.getUbicacion(), tipo, kg, r.getPuntosGenerados()});
            txtKilogramos.setText("");

            if (contenedor.estaCercaDeLlenarse()) {
                JOptionPane.showMessageDialog(this,
                        "Atencion: el contenedor " + contenedor.getUbicacion()
                                + " supera el 80% de su capacidad",
                        "Alerta de capacidad", JOptionPane.WARNING_MESSAGE);
            }
        } catch (CapacidadExcedidaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Capacidad excedida", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error de validacion", JOptionPane.ERROR_MESSAGE);
        }
    }
}
