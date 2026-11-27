package gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Formulario extends JPanel {
    private JPanel rotulos;
    private JPanel campos;

    public Formulario() {
        super(new BorderLayout(10, 0));
        rotulos = new JPanel(new GridLayout(0, 1, 0, 6));
        campos = new JPanel(new GridLayout(0, 1, 0, 6));
        add(rotulos, BorderLayout.WEST);
        add(campos, BorderLayout.CENTER);
    }

    public void adicionar(String rotulo, JComponent campo) {
        rotulos.add(new JLabel(rotulo));
        campos.add(campo);
    }
}
