package jdbc.ejercicio7;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

public class EmpleadosAvanzadoVista extends JFrame {
    private final EmpleadoDAO dao = new EmpleadoDAO();
    private final JTextField campoId = new JTextField(8);
    private final JTextField campoNombre = new JTextField(18);
    private final JComboBox<Departamento> comboDepartamentos = new JComboBox<>();
    private final JLabel vistaFoto = new JLabel("Sin foto", JLabel.CENTER);
    private final DefaultTableModel modeloTabla = new DefaultTableModel(new Object[]{"ID", "Nombre", "Departamento", "Foto"}, 0);
    private final JTable tabla = new JTable(modeloTabla);
    private String rutaFotoSeleccionada;

    public EmpleadosAvanzadoVista() {
        super("CRUD avanzado de empleados");
        setSize(930, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        campoId.setEditable(false);
        vistaFoto.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        add(crearFormulario(), BorderLayout.WEST);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                cargarSeleccionEnFormulario();
            }
        });

        cargarDepartamentos();
        cargarTabla();
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 7, 7, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        agregarFila(panel, gbc, 0, "ID:", campoId);
        agregarFila(panel, gbc, 1, "Nombre:", campoNombre);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Departamento:"), gbc);
        gbc.gridx = 1;
        panel.add(comboDepartamentos, gbc);

        JButton botonFoto = new JButton("Buscar Foto");
        botonFoto.addActionListener(e -> buscarFoto());
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(botonFoto, gbc);

        gbc.gridy = 4;
        gbc.ipady = 90;
        panel.add(vistaFoto, gbc);
        gbc.ipady = 0;

        JButton botonGuardar = new JButton("Guardar");
        JButton botonModificar = new JButton("Modificar");
        JButton botonEliminar = new JButton("Eliminar");
        botonGuardar.addActionListener(e -> guardar());
        botonModificar.addActionListener(e -> modificar());
        botonEliminar.addActionListener(e -> eliminar());

        gbc.gridy = 5;
        panel.add(botonGuardar, gbc);
        gbc.gridy = 6;
        panel.add(botonModificar, gbc);
        gbc.gridy = 7;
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

    private void cargarDepartamentos() {
        DefaultComboBoxModel<Departamento> modelo = new DefaultComboBoxModel<>();
        for (Departamento departamento : dao.consultarDepartamentos()) {
            modelo.addElement(departamento);
        }
        comboDepartamentos.setModel(modelo);
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Empleado empleado : dao.consultarTodos()) {
            modeloTabla.addRow(new Object[]{
                empleado.getId(),
                empleado.getNombre(),
                empleado.getDepartamento().getNombre(),
                empleado.getFoto()
            });
        }
    }

    private void cargarSeleccionEnFormulario() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            return;
        }
        campoId.setText(modeloTabla.getValueAt(fila, 0).toString());
        campoNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
        seleccionarDepartamento(modeloTabla.getValueAt(fila, 2).toString());
        Object foto = modeloTabla.getValueAt(fila, 3);
        rutaFotoSeleccionada = foto == null ? null : foto.toString();
        mostrarFoto(rutaFotoSeleccionada);
    }

    private void seleccionarDepartamento(String nombreDepartamento) {
        for (int i = 0; i < comboDepartamentos.getItemCount(); i++) {
            Departamento departamento = comboDepartamentos.getItemAt(i);
            if (departamento.getNombre().equals(nombreDepartamento)) {
                comboDepartamentos.setSelectedIndex(i);
                return;
            }
        }
    }

    private void buscarFoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Imagenes", "jpg", "jpeg", "png", "gif"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            rutaFotoSeleccionada = chooser.getSelectedFile().getAbsolutePath();
            mostrarFoto(rutaFotoSeleccionada);
        }
    }

    private void mostrarFoto(String ruta) {
        if (ruta == null || ruta.trim().isEmpty() || !new File(ruta).exists()) {
            vistaFoto.setIcon(null);
            vistaFoto.setText("Sin foto");
            return;
        }
        ImageIcon icono = new ImageIcon(ruta);
        Image imagen = icono.getImage().getScaledInstance(120, 90, Image.SCALE_SMOOTH);
        vistaFoto.setText("");
        vistaFoto.setIcon(new ImageIcon(imagen));
    }

    private Empleado leerEmpleadoFormulario() {
        Departamento departamento = (Departamento) comboDepartamentos.getSelectedItem();
        int id = campoId.getText().trim().isEmpty() ? 0 : Integer.parseInt(campoId.getText());
        return new Empleado(id, campoNombre.getText().trim(), departamento, rutaFotoSeleccionada);
    }

    private void guardar() {
        if (dao.insertar(leerEmpleadoFormulario())) {
            cargarTabla();
            limpiar();
        }
    }

    private void modificar() {
        if (campoId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado para modificar.");
            return;
        }
        if (dao.modificar(leerEmpleadoFormulario())) {
            cargarTabla();
            limpiar();
        }
    }

    private void eliminar() {
        if (campoId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado para eliminar.");
            return;
        }
        if (dao.eliminar(Integer.parseInt(campoId.getText()))) {
            cargarTabla();
            limpiar();
        }
    }

    private void limpiar() {
        campoId.setText("");
        campoNombre.setText("");
        rutaFotoSeleccionada = null;
        mostrarFoto(null);
        if (comboDepartamentos.getItemCount() > 0) {
            comboDepartamentos.setSelectedIndex(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmpleadosAvanzadoVista().setVisible(true));
    }
}

class Departamento {
    private final int id;
    private final String nombre;

    Departamento(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    int getId() {
        return id;
    }

    String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}

class Empleado {
    private final int id;
    private final String nombre;
    private final Departamento departamento;
    private final String foto;

    Empleado(int id, String nombre, Departamento departamento, String foto) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
        this.foto = foto;
    }

    int getId() {
        return id;
    }

    String getNombre() {
        return nombre;
    }

    Departamento getDepartamento() {
        return departamento;
    }

    String getFoto() {
        return foto;
    }
}

class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/empresa_db";
    private static final String USER = "root";
    private static final String PASSWORD = "tu_contrasena_aqui";

    static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

class EmpleadoDAO {
    boolean insertar(Empleado empleado) {
        String sql = "INSERT INTO empleados (nombre, id_depto, foto) VALUES (?, ?, ?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, empleado.getNombre());
            ps.setInt(2, empleado.getDepartamento().getId());
            ps.setString(3, empleado.getFoto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
            return false;
        }
    }

    boolean modificar(Empleado empleado) {
        String sql = "UPDATE empleados SET nombre = ?, id_depto = ?, foto = ? WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, empleado.getNombre());
            ps.setInt(2, empleado.getDepartamento().getId());
            ps.setString(3, empleado.getFoto());
            ps.setInt(4, empleado.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al modificar: " + e.getMessage());
            return false;
        }
    }

    boolean eliminar(int id) {
        String sql = "DELETE FROM empleados WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    List<Departamento> consultarDepartamentos() {
        List<Departamento> departamentos = new ArrayList<>();
        String sql = "SELECT id_depto, nombre_depto FROM departamentos ORDER BY nombre_depto";
        try (Connection conn = ConexionDB.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                departamentos.add(new Departamento(rs.getInt("id_depto"), rs.getString("nombre_depto")));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar departamentos: " + e.getMessage());
        }
        return departamentos;
    }

    List<Empleado> consultarTodos() {
        List<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT e.id, e.nombre, e.foto, d.id_depto, d.nombre_depto "
            + "FROM empleados e "
            + "INNER JOIN departamentos d ON e.id_depto = d.id_depto "
            + "ORDER BY e.id";
        try (Connection conn = ConexionDB.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Departamento departamento = new Departamento(rs.getInt("id_depto"), rs.getString("nombre_depto"));
                empleados.add(new Empleado(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    departamento,
                    rs.getString("foto")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar empleados: " + e.getMessage());
        }
        return empleados;
    }
}
