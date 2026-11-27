package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;

import excecao.ValorIndefinidoException;
import modelo.Corrida;
import modelo.Empresa;
import modelo.Motorista;
import modelo.Passageiro;
import modelo.Pessoa;

public class PainelConsultas extends JPanel implements PainelAtualizavel, ActionListener {
    private Empresa empresa;

    private CampoBuscaPessoa buscaPassageiro, buscaMotorista;
    private JTextArea taPassageiro, taMotorista;

    public PainelConsultas(Empresa empresa) {
        super(new BorderLayout());
        this.empresa = empresa;

        buscaPassageiro = new CampoBuscaPessoa() {
            @Override
            protected List<Pessoa> buscar(String texto) {
                List<Pessoa> lista = new ArrayList<Pessoa>();
                for (Passageiro p : empresa.buscarPassageiros(texto)) {
                    lista.add(p);
                }
                return lista;
            }
        };
        buscaMotorista = new CampoBuscaPessoa() {
            @Override
            protected List<Pessoa> buscar(String texto) {
                List<Pessoa> lista = new ArrayList<Pessoa>();
                for (Motorista m : empresa.buscarMotoristas(texto)) {
                    lista.add(m);
                }
                return lista;
            }
        };
        buscaPassageiro.addActionListener(this);
        buscaMotorista.addActionListener(this);
        taPassageiro = criarArea();
        taMotorista = criarArea();

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Passageiro", montarAba(buscaPassageiro, taPassageiro));
        abas.addTab("Motorista", montarAba(buscaMotorista, taMotorista));
        add(abas, BorderLayout.CENTER);
    }

    private JTextArea criarArea() {
        JTextArea ta = new JTextArea();
        ta.setEditable(false);
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        return ta;
    }

    private JPanel montarAba(JPanel busca, JTextArea area) {
        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.add(busca);
        JPanel p = new JPanel(new BorderLayout());
        p.add(topo, BorderLayout.NORTH);
        p.add(new JScrollPane(area), BorderLayout.CENTER);
        return p;
    }

    @Override
    public void atualizar() {
        buscaPassageiro.atualizar();
        buscaMotorista.atualizar();
        mostrarPassageiro();
        mostrarMotorista();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        mostrarPassageiro();
        mostrarMotorista();
    }

    private void mostrarPassageiro() {
        Passageiro p = (Passageiro) buscaPassageiro.getSelecionada();
        if (p == null) {
            taPassageiro.setText("Pesquise e selecione um passageiro.");
            return;
        }
        String t = p + " - Tel: " + p.getTelefone() + "\n";
        t += "Corridas: " + p.getCorridas().size() + "\n\n";
        for (Corrida c : p.getCorridas()) {
            t += c;
            try {
                t += "  " + Mensagens.dinheiro(c.calcularValorFinal());
            } catch (ValorIndefinidoException ex) {
                t += "  (valor a definir)";
            }
            t += "\n";
        }
        taPassageiro.setText(t);
        taPassageiro.setCaretPosition(0);
    }

    private void mostrarMotorista() {
        Motorista m = (Motorista) buscaMotorista.getSelecionada();
        if (m == null) {
            taMotorista.setText("Pesquise e selecione um motorista.");
            return;
        }
        String t = m.getNome() + " (CPF " + m.getCpfFormatado() + ") - Tel: " + m.getTelefone()
                + " - CNH: " + m.getCnh() + "\n";
        t += "Veículo: " + m.getVeiculo() + "\n";
        if (m.isDisponivel()) {
            t += "Situação: Disponível\n";
        } else {
            t += "Situação: Indisponível\n";
        }
        if (m.getAvaliacoes().isEmpty()) {
            t += "Sem avaliações.\n";
        } else {
            t += "Média das avaliações: " + String.format("%.2f", m.getMediaAvaliacoes())
                    + " (" + m.getAvaliacoes().size() + " avaliações)\n";
        }
        taMotorista.setText(t);
        taMotorista.setCaretPosition(0);
    }
}
