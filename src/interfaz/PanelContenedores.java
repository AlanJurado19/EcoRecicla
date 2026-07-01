package interfaz;

import negocio.GestorContenedores;
import modelo.Contenedor;
import modelo.TipoMaterial;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Panel de la interfaz grafica para el modulo de Contenedores.
// Permite registrar contenedores y ver su nivel de llenado.
public class PanelContenedores extends JPanel {
    private GestorContenedores gestor;
    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private JTextField txtUbicacion, txtCapacidad;
    private JComboBox<TipoMaterial> comboTipo;

    public PanelContenedores(GestorContenedores gestor) {
        this.gestor = gestor;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 5, 5));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Registrar Contenedor"));

        panelFormulario.add(new JLabel("Ubicacion:"));
        txtUbicacion = new JTextField();
        panelFormulario.add(txtUbicacion);

        panelFormulario.add(new JLabel("Tipo de material:"));
        comboTipo = new JComboBox<>(TipoMaterial.values());
        panelFormulario.add(comboTipo);

        panelFormulario.add(new JLabel("Capacidad maxima (kg):"));
        txtCapacidad = new JTextField();
        panelFormulario.add(txtCapacidad);

        JButton btnRegistrar = new JButton("Registrar Contenedor");
        panelFormulario.add(btnRegistrar);

        JButton btnEliminar = new JButton("Eliminar Seleccionado");
        panelFormulario.add(btnEliminar);

        modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Ubicacion", "Tipo", "Capacidad Max", "Actual", "% Llenado"}, 0);
        tabla = new JTable(modeloTabla);

        add(panelFormulario, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registrar(e);
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                eliminar(e);
            }
        });
    }

    private void registrar(ActionEvent e) {
        String ubicacion = txtUbicacion.getText().trim();
        String capacidadTexto = txtCapacidad.getText().trim();

        if (ubicacion.isEmpty() || capacidadTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios",
                    "Error de validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double capacidad;
        try {
            capacidad = Double.parseDouble(capacidadTexto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La capacidad debe ser un numero valido",
                    "Error de validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (capacidad <= 0) {
            JOptionPane.showMessageDialog(this, "La capacidad debe ser mayor a cero",
                    "Error de validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }

        TipoMaterial tipo = (TipoMaterial) comboTipo.getSelectedItem();
        Contenedor c = gestor.registrar(ubicacion, tipo, capacidad);
        modeloTabla.addRow(new Object[]{c.getId(), c.getUbicacion(), c.getTipoMaterial(),
                c.getCapacidadMaximaKg(), c.getCantidadActualKg(), c.getPorcentajeLlenado() + "%"});

        txtUbicacion.setText("");
        txtCapacidad.setText("");
    }

    private void eliminar(ActionEvent e) {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un contenedor de la tabla",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) modeloTabla.getValueAt(fila, 0);
        gestor.eliminar(id);
        modeloTabla.removeRow(fila);
    }
}
