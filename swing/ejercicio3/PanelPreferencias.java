package swing.ejercicio3;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class PanelPreferencias extends JFrame {
    private final JLabel etiquetaOpciones;

    public PanelPreferencias() {
        super("Panel de preferencias");
        setSize(420, 170);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        etiquetaOpciones = new JLabel("Opciones seleccionadas: Ninguna", JLabel.CENTER);
        JButton botonConfigurar = new JButton("Configurar Preferencias");
        botonConfigurar.addActionListener(e -> {
            PreferenciasDialog dialogo = new PreferenciasDialog(this);
            dialogo.setVisible(true);
        });

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.add(etiquetaOpciones, BorderLayout.CENTER);
        panel.add(botonConfigurar, BorderLayout.SOUTH);
        add(panel);
    }

    private void actualizarPreferencias(List<String> opciones) {
        if (opciones.isEmpty()) {
            etiquetaOpciones.setText("Opciones seleccionadas: Ninguna");
        } else {
            etiquetaOpciones.setText("Opciones seleccionadas: " + String.join(", ", opciones));
        }
    }

    private static class PreferenciasDialog extends JDialog {
        private final JCheckBox chkModoOscuro = new JCheckBox("Modo Oscuro");
        private final JCheckBox chkNotificaciones = new JCheckBox("Notificaciones");
        private final JCheckBox chkAutoguardado = new JCheckBox("Autoguardado");

        PreferenciasDialog(PanelPreferencias owner) {
            super(owner, "Preferencias", true);
            setSize(300, 200);
            setLocationRelativeTo(owner);
            setLayout(new BorderLayout(10, 10));

            JPanel opciones = new JPanel(new GridLayout(3, 1));
            opciones.add(chkModoOscuro);
            opciones.add(chkNotificaciones);
            opciones.add(chkAutoguardado);

            JButton botonAceptar = new JButton("Aceptar");
            botonAceptar.addActionListener(e -> {
                List<String> seleccionadas = new ArrayList<>();
                if (chkModoOscuro.isSelected()) {
                    seleccionadas.add("Modo Oscuro");
                }
                if (chkNotificaciones.isSelected()) {
                    seleccionadas.add("Notificaciones");
                }
                if (chkAutoguardado.isSelected()) {
                    seleccionadas.add("Autoguardado");
                }
                owner.actualizarPreferencias(seleccionadas);
                dispose();
            });

            add(opciones, BorderLayout.CENTER);
            add(botonAceptar, BorderLayout.SOUTH);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PanelPreferencias().setVisible(true));
    }
}
