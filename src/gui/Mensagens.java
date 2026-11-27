package gui;

import java.awt.Component;

import javax.swing.JOptionPane;

public class Mensagens {
    public static void erro(Component pai, Exception e) {
        JOptionPane.showMessageDialog(pai, e.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    public static void info(Component pai, String mensagem) {
        JOptionPane.showMessageDialog(pai, mensagem, "Transporte App", JOptionPane.INFORMATION_MESSAGE);
    }

    public static String dinheiro(double valor) {
        return String.format("R$ %.2f", valor);
    }
}
