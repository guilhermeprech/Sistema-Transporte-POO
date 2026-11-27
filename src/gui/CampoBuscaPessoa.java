package gui;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import modelo.Pessoa;

public abstract class CampoBuscaPessoa extends JPanel {
    private JTextField tfBusca;
    private JComboBox<Pessoa> cbResultados;
    private JLabel lbQuantidade;

    public CampoBuscaPessoa() {
        super(new FlowLayout(FlowLayout.LEFT, 5, 0));

        tfBusca = new JTextField(12);
        cbResultados = new JComboBox<Pessoa>();
        cbResultados.setPreferredSize(new Dimension(330, 26));
        lbQuantidade = new JLabel();

        tfBusca.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                atualizar();
            }
        });

        add(new JLabel("Pesquisar:"));
        add(tfBusca);
        add(cbResultados);
        add(lbQuantidade);
    }

    protected abstract List<Pessoa> buscar(String texto);

    public void atualizar() {
        Pessoa anterior = getSelecionada();
        List<Pessoa> resultado = buscar(tfBusca.getText());
        cbResultados.removeAllItems();
        for (Pessoa p : resultado) {
            cbResultados.addItem(p);
        }
        if (anterior != null && resultado.contains(anterior)) {
            cbResultados.setSelectedItem(anterior);
        }
        lbQuantidade.setText(resultado.size() + " encontrado(s)");
    }

    public Pessoa getSelecionada() {
        return (Pessoa) cbResultados.getSelectedItem();
    }

    public void limpar() {
        tfBusca.setText("");
        atualizar();
    }

    public void addActionListener(ActionListener ouvinte) {
        cbResultados.addActionListener(ouvinte);
    }
}
