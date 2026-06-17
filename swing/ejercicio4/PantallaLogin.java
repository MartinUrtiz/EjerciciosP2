package swing.ejercicio4;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Arrays;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class PantallaLogin extends JFrame {
    private static final char[] CLAVE_SECRETA = "java123".toCharArray();
    private final JTextField campoUsuario = new JTextField(20);
    private final JPasswordField campoClave = new JPasswordField("", 20);

    public PantallaLogin() {
        super("Pantalla de autenticacion");
        setSize(380, 190);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        campoClave.setEchoChar('*');

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Usuario:"), gbc);
        gbc.gridx = 1;
        panel.add(campoUsuario, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1;
        panel.add(campoClave, gbc);

        JButton botonAcceder = new JButton("Acceder");
        botonAcceder.addActionListener(e -> validarAcceso());
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(botonAcceder, gbc);

        add(panel);
    }

    private void validarAcceso() {
        char[] claveIngresada = campoClave.getPassword();
        boolean coincide = Arrays.equals(CLAVE_SECRETA, claveIngresada);
        Arrays.fill(claveIngresada, '\0');

        if (coincide) {
            JOptionPane.showMessageDialog(this, "Acceso correcto. Bienvenido/a " + campoUsuario.getText().trim() + ".");
        } else {
            JOptionPane.showMessageDialog(this, "Contraseña incorrecta.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PantallaLogin().setVisible(true));
    }
}
