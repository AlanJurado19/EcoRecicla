package interfaz;

import negocio.GestorRecicladores;
import modelo.Reciclador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Panel de la interfaz grafica para el modulo de Recicladores.
// Permite registrar, listar y eliminar recicladores.
public class PanelRecicladores extends JPanel {
    private GestorRecicladores gestor;
    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private JTextField txtNombre, txtCedula, txtEmail;

    public PanelRecicladores(GestorRecicladores gestor) {
        this.gestor = gestor;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 5, 5));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Registrar Reciclador"));

        panelFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Cedula:"));
        txtCedula = new JTextField();
        panelFormulario.add(txtCedula);

        panelFormulario.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panelFormulario.add(txtEmail);

        JButton btnRegistrar = new JButton("Registrar Reciclador");
        panelFormulario.add(btnRegistrar);

        JButton btnEliminar = new JButton("Eliminar Seleccionado");
        panelFormulario.add(btnEliminar);

        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Nombre", "Cedula", "Email", "Puntos"}, 0);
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
        String nombre = txtNombre.getText().trim();
        String cedula = txtCedula.getText().trim();
        String email = txtEmail.getText().trim();

        if (nombre.isEmpty() || cedula.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios",
                    "Error de validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Reciclador r = gestor.registrar(nombre, cedula, email);
        modeloTabla.addRow(new Object[]{r.getId(), r.getNombre(), r.getCedula(), r.getEmail(), r.getPuntosAcumulados()});

        txtNombre.setText("");
        txtCedula.setText("");
        txtEmail.setText("");
    }

    private void eliminar(ActionEvent e) {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un reciclador de la tabla",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) modeloTabla.getValueAt(fila, 0);
        gestor.eliminar(id);
        modeloTabla.removeRow(fila);
    }
}
