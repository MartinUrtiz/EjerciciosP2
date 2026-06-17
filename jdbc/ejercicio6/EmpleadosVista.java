package jdbc.ejercicio6;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class EmpleadosVista extends JFrame {
    private final EmpleadoDAO dao = new EmpleadoDAO();
    private final JTextField campoId = new JTextField(8);
    private final JTextField campoNombre = new JTextField(18);
    private final JTextField campoDepartamento = new JTextField(18);
    private final DefaultTableModel modeloTabla = new DefaultTableModel(new Object[]{"ID", "Nombre", "Departamento"}, 0);
    private final JTable tabla = new JTable(modeloTabla);

    public EmpleadosVista() {
        super("Empleados - JTable");
        setSize(760, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        campoId.setEditable(false);

        JPanel formulario = crearFormulario();
        add(formulario, BorderLayout.WEST);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    campoId.setText(modeloTabla.getValueAt(fila, 0).toString());
                    campoNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
                    campoDepartamento.setText(modeloTabla.getValueAt(fila, 2).toString());
                }
            }
        });

        cargarTabla();
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        agregarFila(panel, gbc, 0, "ID:", campoId);
        agregarFila(panel, gbc, 1, "Nombre:", campoNombre);
        agregarFila(panel, gbc, 2, "Departamento:", campoDepartamento);

        JButton botonModificar = new JButton("Modificar");
        JButton botonEliminar = new JButton("Eliminar");
        botonModificar.addActionListener(e -> modificarSeleccionado());
        botonEliminar.addActionListener(e -> eliminarSeleccionado());

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(botonModificar, gbc);
        gbc.gridy = 4;
        panel.add(botonEliminar, gbc);
        return panel;
    }

    private void agregarFila(JPanel panel, GridBagConstraints gbc, int fila, String texto, JTextField campo) {
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 1;
        panel.add(new JLabel(texto), gbc);
        gbc.gridx = 1;
        panel.add(campo, gbc);
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Empleado empleado : dao.consultarTodos()) {
            modeloTabla.addRow(new Object[]{empleado.getId(), empleado.getNombre(), empleado.getDepartamento()});
        }
    }

    private void modificarSeleccionado() {
        if (campoId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado de la tabla.");
            return;
        }
        Empleado empleado = new Empleado(
            Integer.parseInt(campoId.getText()),
            campoNombre.getText().trim(),
            campoDepartamento.getText().trim()
        );
        if (dao.modificar(empleado)) {
            cargarTabla();
            limpiarCampos();
        }
    }

    private void eliminarSeleccionado() {
        if (campoId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado de la tabla.");
            return;
        }
        if (dao.eliminar(Integer.parseInt(campoId.getText()))) {
            cargarTabla();
            limpiarCampos();
        }
    }

    private void limpiarCampos() {
        campoId.setText("");
        campoNombre.setText("");
        campoDepartamento.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmpleadosVista().setVisible(true));
    }
}
