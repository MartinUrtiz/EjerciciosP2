package swing.ejercicio2;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class MiniEditor extends JFrame {
    private final JTextArea areaTexto;

    public MiniEditor() {
        super("Mini editor de texto");
        setSize(600, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        areaTexto = new JTextArea();
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);

        JMenuBar barraMenu = new JMenuBar();
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemLimpiar = new JMenuItem("Limpiar texto");
        JMenuItem itemSalir = new JMenuItem("Salir");

        itemLimpiar.addActionListener(e -> areaTexto.setText(""));
        itemSalir.addActionListener(e -> System.exit(0));

        menuArchivo.add(itemLimpiar);
        menuArchivo.add(itemSalir);
        barraMenu.add(menuArchivo);
        setJMenuBar(barraMenu);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MiniEditor().setVisible(true));
    }
}
