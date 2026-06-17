package swing.ejercicio1;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class FormularioBasico extends JFrame implements ActionListener {
    private final JTextField campoNombre;
    private final JLabel etiquetaResultado;

    public FormularioBasico() {
        super("Formulario basico");
        setSize(420, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel panelEntrada = new JPanel(new FlowLayout());

        JLabel etiquetaNombre = new JLabel("Introduce tu nombre:");
        campoNombre = new JTextField(20);
        JButton botonSaludar = new JButton("Saludar");
        botonSaludar.addActionListener(this);

        etiquetaResultado = new JLabel(" ");
        etiquetaResultado.setHorizontalAlignment(JLabel.CENTER);

        panelEntrada.add(etiquetaNombre);
        panelEntrada.add(campoNombre);
        panelEntrada.add(botonSaludar);

        panel.add(panelEntrada, BorderLayout.CENTER);
        panel.add(etiquetaResultado, BorderLayout.SOUTH);
        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String nombre = campoNombre.getText().trim();
        if (nombre.isEmpty()) {
            etiquetaResultado.setText("Introduce un nombre para saludar.");
        } else {
            etiquetaResultado.setText("¡Hola, " + nombre + "!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormularioBasico().setVisible(true));
    }
}
