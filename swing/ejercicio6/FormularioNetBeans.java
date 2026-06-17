package swing.ejercicio6;

import java.awt.EventQueue;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.WindowConstants;

public class FormularioNetBeans extends JFrame {
    private JButton botonMostrar;
    private JLabel etiquetaNombre;
    private JLabel etiquetaTitulo;
    private JPanel panelPrincipal;
    private JTextField campoNombre;

    public FormularioNetBeans() {
        initComponents();
    }

    private void initComponents() {
        panelPrincipal = new JPanel();
        etiquetaTitulo = new JLabel("Formulario creado con GroupLayout");
        etiquetaNombre = new JLabel("Nombre:");
        campoNombre = new JTextField();
        botonMostrar = new JButton("Mostrar");

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("Ejercicio 6 - GUI Designer");

        botonMostrar.addActionListener(evt -> {
            String nombre = campoNombre.getText().trim();
            JOptionPane.showMessageDialog(this, nombre.isEmpty() ? "No se ingreso nombre." : "Hola, " + nombre);
        });

        GroupLayout panelPrincipalLayout = new GroupLayout(panelPrincipal);
        panelPrincipal.setLayout(panelPrincipalLayout);
        panelPrincipalLayout.setAutoCreateGaps(true);
        panelPrincipalLayout.setAutoCreateContainerGaps(true);

        panelPrincipalLayout.setHorizontalGroup(
            panelPrincipalLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(etiquetaTitulo)
                .addGroup(panelPrincipalLayout.createSequentialGroup()
                    .addComponent(etiquetaNombre)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(campoNombre, GroupLayout.PREFERRED_SIZE, 220, GroupLayout.PREFERRED_SIZE))
                .addComponent(botonMostrar, GroupLayout.Alignment.TRAILING)
        );

        panelPrincipalLayout.setVerticalGroup(
            panelPrincipalLayout.createSequentialGroup()
                .addComponent(etiquetaTitulo)
                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelPrincipalLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(etiquetaNombre)
                    .addComponent(campoNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(botonMostrar)
        );

        add(panelPrincipal);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FormularioNetBeans().setVisible(true));
    }
}
