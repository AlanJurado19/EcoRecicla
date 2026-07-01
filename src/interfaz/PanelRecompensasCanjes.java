package interfaz;

import negocio.GestorRecompensas;
import negocio.GestorCanjes;
import negocio.GestorRecicladores;
import negocio.SaldoInsuficienteException;
import modelo.Recompensa;
import modelo.Reciclador;
import modelo.Canje;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Panel de la interfaz grafica para el modulo de Recompensas y Canjes.
// Arriba se registran las recompensas disponibles.
// Abajo se realizan los canjes de puntos por recompensas.
public class PanelRecompensasCanjes extends JPanel {
    private GestorRecompensas gestorRecompensas;
    private GestorCanjes gestorCanjes;
    private GestorRecicladores gestorRecicladores;

    private DefaultTableModel modeloRecompensas;
    private DefaultTableModel modeloCanjes;
    private JTable tablaRecompensas;
    private JTable tablaCanjes;

    private JTextField txtNombre, txtDescripcion, txtPuntos, txtStock;
    private JComboBox<Reciclador> comboReciclador;
    private JComboBox<Recompensa> comboRecompensa;

    public PanelRecompensasCanjes(GestorRecompensas gestorRecompensas, GestorCanjes gestorCanjes,
                                   GestorRecicladores gestorRecicladores) {
        this.gestorRecompensas = gestorRecompensas;
        this.gestorCanjes = gestorCanjes;
        this.gestorRecicladores = gestorRecicladores;

        setLayout(new GridLayout(2, 1, 5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(construirPanelRecompensas());
        add(construirPanelCanjes());

        actualizarCombos();
    }

    private JPanel construirPanelRecompensas() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Recompensas"));

        JPanel form = new JPanel(new GridLayout(1, 5, 5, 5));
        txtNombre = new JTextField();
        txtDescripcion = new JTextField();
        txtPuntos = new JTextField();
        txtStock = new JTextField();
        JButton btnRegistrar = new JButton("Registrar");

        form.add(txtNombre);
        form.add(txtDescripcion);
        form.add(txtPuntos);
        form.add(txtStock);
        form.add(btnRegistrar);

        modeloRecompensas = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Descripcion", "Puntos Requeridos", "Stock"}, 0);
        tablaRecompensas = new JTable(modeloRecompensas);

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaRecompensas), BorderLayout.CENTER);

        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registrarRecompensa(e);
            }
        });
        return panel;
    }

    private JPanel construirPanelCanjes() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Canjes"));

        JPanel form = new JPanel(new GridLayout(1, 4, 5, 5));
        comboReciclador = new JComboBox<>();
        comboRecompensa = new JComboBox<>();
        JButton btnActualizar = new JButton("Actualizar Listas");
        JButton btnCanjear = new JButton("Realizar Canje");

        form.add(comboReciclador);
        form.add(comboRecompensa);
        form.add(btnActualizar);
        form.add(btnCanjear);

        modeloCanjes = new DefaultTableModel(
                new Object[]{"ID", "Reciclador", "Recompensa", "Puntos Usados"}, 0);
        tablaCanjes = new JTable(modeloCanjes);

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaCanjes), BorderLayout.CENTER);

        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actualizarCombos();
            }
        });

        btnCanjear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                realizarCanje(e);
            }
        });

        return panel;
    }

    private void actualizarCombos() {
        comboReciclador.removeAllItems();
        for (Reciclador r : gestorRecicladores.listar()) {
            comboReciclador.addItem(r);
        }
        comboRecompensa.removeAllItems();
        for (Recompensa r : gestorRecompensas.listar()) {
            comboRecompensa.addItem(r);
        }
    }

    private void registrarRecompensa(ActionEvent e) {
        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String puntosTexto = txtPuntos.getText().trim();
        String stockTexto = txtStock.getText().trim();

        if (nombre.isEmpty() || puntosTexto.isEmpty() || stockTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre, puntos y stock son obligatorios",
                    "Error de validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double puntos;
        int stock;
        try {
            puntos = Double.parseDouble(puntosTexto);
            stock = Integer.parseInt(stockTexto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Puntos y stock deben ser numeros validos",
                    "Error de validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Recompensa r = gestorRecompensas.registrar(nombre, descripcion, puntos, stock);
        modeloRecompensas.addRow(new Object[]{r.getId(), r.getNombre(), r.getDescripcion(),
                r.getPuntosRequeridos(), r.getStock()});

        txtNombre.setText("");
        txtDescripcion.setText("");
        txtPuntos.setText("");
        txtStock.setText("");

        actualizarCombos();
    }

    private void realizarCanje(ActionEvent e) {
        Reciclador reciclador = (Reciclador) comboReciclador.getSelectedItem();
        Recompensa recompensa = (Recompensa) comboRecompensa.getSelectedItem();

        if (reciclador == null || recompensa == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe registrar al menos un reciclador y una recompensa primero",
                    "Error de validacion", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Canje c = gestorCanjes.realizarCanje(reciclador, recompensa);
            modeloCanjes.addRow(new Object[]{c.getId(), reciclador.getNombre(),
                    recompensa.getNombre(), c.getPuntosUtilizados()});
            JOptionPane.showMessageDialog(this, "Canje realizado con exito",
                    "Exito", JOptionPane.INFORMATION_MESSAGE);
        } catch (SaldoInsuficienteException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Canje no realizado", JOptionPane.ERROR_MESSAGE);
        }
    }
}
