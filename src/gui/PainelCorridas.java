package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import excecao.RegraNegocioException;
import excecao.ValorIndefinidoException;
import modelo.Corrida;
import modelo.Empresa;
import modelo.Motorista;
import modelo.Pessoa;
import modelo.StatusCorrida;

public class PainelCorridas extends JPanel implements PainelAtualizavel, ActionListener {
    private Empresa empresa;
    private AlteracaoListener ouvinte;

    private DefaultTableModel modeloTabela;
    private JTable tabela;

    private CampoBuscaPessoa buscaMotorista;
    private JButton bAceitar, bIniciar, bFinalizar, bCancelar, bAvaliar;
    private JTextArea taDetalhes;

    public PainelCorridas(Empresa empresa, AlteracaoListener ouvinte) {
        super(new BorderLayout(5, 5));
        this.empresa = empresa;
        this.ouvinte = ouvinte;

        add(new JLabel(" Clique numa corrida para ver o custo e a avaliação e para alterar o status."),
                BorderLayout.NORTH);
        add(new JScrollPane(montarTabela()), BorderLayout.CENTER);
        add(montarParteDeBaixo(), BorderLayout.SOUTH);
    }

    private JTable montarTabela() {
        modeloTabela = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
        List<String> colunas = new ArrayList<String>();
        colunas.add("Nº");
        colunas.add("Passageiro");
        colunas.add("Motorista");
        colunas.add("Veículo");
        colunas.add("Origem");
        colunas.add("Destino");
        colunas.add("Km");
        colunas.add("Categoria");
        colunas.add("Pagamento");
        colunas.add("Status");
        colunas.add("Valor final");
        colunas.add("Avaliação");
        for (String coluna : colunas) {
            modeloTabela.addColumn(coluna);
        }

        tabela = new JTable(modeloTabela);

        tabela.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                mostrarDetalhes();
            }
        });
        return tabela;
    }

    private JPanel montarParteDeBaixo() {
        buscaMotorista = new CampoBuscaPessoa() {
            @Override
            protected List<Pessoa> buscar(String texto) {
                return motoristasParaAceite(texto);
            }
        };
        bAceitar = new JButton("Aceitar corrida");
        bAceitar.addActionListener(this);
        JPanel aceite = new JPanel(new FlowLayout(FlowLayout.LEFT));
        aceite.add(new JLabel("Motorista:"));
        aceite.add(buscaMotorista);
        aceite.add(bAceitar);

        taDetalhes = new JTextArea(13, 60);
        taDetalhes.setEditable(false);
        taDetalhes.setFont(new Font("Monospaced", Font.PLAIN, 13));

        bIniciar = new JButton("Iniciar");
        bFinalizar = new JButton("Finalizar");
        bCancelar = new JButton("Cancelar");
        bAvaliar = new JButton("Avaliar");
        bIniciar.addActionListener(this);
        bFinalizar.addActionListener(this);
        bCancelar.addActionListener(this);
        bAvaliar.addActionListener(this);
        JPanel botoes = new JPanel(new GridLayout(0, 1, 0, 8));
        botoes.add(bIniciar);
        botoes.add(bFinalizar);
        botoes.add(bCancelar);
        botoes.add(bAvaliar);
        JPanel lateral = new JPanel(new BorderLayout());
        lateral.add(botoes, BorderLayout.NORTH);

        JPanel baixo = new JPanel(new BorderLayout(8, 5));
        baixo.add(aceite, BorderLayout.NORTH);
        baixo.add(new JScrollPane(taDetalhes), BorderLayout.CENTER);
        baixo.add(lateral, BorderLayout.EAST);
        return baixo;
    }

    @Override
    public void atualizar() {
        int selecionada = tabela.getSelectedRow();
        modeloTabela.setRowCount(0);
        for (Corrida c : empresa.getCorridas()) {
            modeloTabela.addRow(linhaDaTabela(c));
        }
        if (selecionada >= 0 && selecionada < modeloTabela.getRowCount()) {
            tabela.setRowSelectionInterval(selecionada, selecionada);
        }
        mostrarDetalhes();
    }

    private Vector<Object> linhaDaTabela(Corrida c) {
        Vector<Object> linha = new Vector<Object>();
        linha.add(c.getId());
        linha.add(c.getPassageiro().getNome());
        if (c.getMotorista() == null) {
            linha.add("-");
            linha.add("-");
        } else {
            linha.add(c.getMotorista().getNome());
            linha.add(c.getMotorista().getVeiculo().toString());
        }
        linha.add(c.getOrigem());
        linha.add(c.getDestino());
        linha.add(c.getDistanciaKm());
        linha.add(c.getCategoria().getNome());
        linha.add(c.getFormaPagamento().getNome());
        linha.add(c.getStatus().getDescricao());
        try {
            linha.add(Mensagens.dinheiro(c.calcularValorFinal()));
        } catch (ValorIndefinidoException e) {
            linha.add("a definir");
        }
        if (c.getAvaliacao() == null) {
            linha.add("-");
        } else {
            linha.add(c.getAvaliacao().getNota() + "/5");
        }
        return linha;
    }

    private Corrida getSelecionada() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            return null;
        }
        return empresa.getCorridas().get(linha);
    }

    private List<Pessoa> motoristasParaAceite(String texto) {
        List<Pessoa> lista = new ArrayList<Pessoa>();
        Corrida c = getSelecionada();
        if (c == null) {
            return lista;
        }
        for (Motorista m : empresa.buscarMotoristasDisponiveis(c.getCategoria(), texto)) {
            lista.add(m);
        }
        return lista;
    }

    private void mostrarDetalhes() {
        buscaMotorista.atualizar();
        Corrida c = getSelecionada();
        if (c == null) {
            taDetalhes.setText("Nenhuma corrida selecionada.");
            return;
        }
        String t = "Corrida #" + c.getId() + "  -  " + c.getStatus().getDescricao().toUpperCase() + "\n\n";
        t += "Passageiro : " + c.getPassageiro() + "\n";
        if (c.getMotorista() == null) {
            t += "Motorista  : -\n";
            t += "Veículo    : -\n";
        } else {
            t += "Motorista  : " + c.getMotorista().getNome() + "\n";
            t += "Veículo    : " + c.getMotorista().getVeiculo() + "\n";
        }
        t += "Trajeto    : " + c.getOrigem() + " -> " + c.getDestino() + " (" + c.getDistanciaKm() + " km)\n";
        t += "Categoria  : " + c.getCategoria().getDescricao() + "\n";
        t += "Pagamento  : " + c.getFormaPagamento().getDescricao() + "\n\n";

        t += "CUSTO\n";
        try {
            t += "  Valor da corrida (veículo) ...... " + Mensagens.dinheiro(c.calcularValorBase()) + "\n";
            t += "  Com a categoria ................. " + Mensagens.dinheiro(c.calcularValorComCategoria()) + "\n";
            t += "  Valor final (pagamento) ......... " + Mensagens.dinheiro(c.calcularValorFinal()) + "\n";
        } catch (ValorIndefinidoException ex) {
            t += "  " + ex.getMessage() + "\n";
        }

        t += "\nAVALIAÇÃO\n";
        if (c.getAvaliacao() == null) {
            t += "  Sem avaliação.\n";
        } else {
            t += "  " + c.getAvaliacao() + "\n";
        }
        taDetalhes.setText(t);
        taDetalhes.setCaretPosition(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Corrida c = getSelecionada();
        if (c == null) {
            Mensagens.info(this, "Selecione uma corrida na tabela.");
            return;
        }
        try {
            if (e.getSource() == bAceitar) {
                aceitar(c);
            }
            if (e.getSource() == bIniciar) {
                c.iniciar();
                ouvinte.dadosAlterados("Corrida #" + c.getId() + " em andamento.");
            }
            if (e.getSource() == bFinalizar) {
                c.finalizar();
                ouvinte.dadosAlterados("Corrida #" + c.getId() + " finalizada.\nValor final: "
                        + Mensagens.dinheiro(c.calcularValorFinal()));
            }
            if (e.getSource() == bCancelar) {
                c.cancelar();
                ouvinte.dadosAlterados("Corrida #" + c.getId() + " cancelada.");
            }
            if (e.getSource() == bAvaliar) {
                avaliar(c);
            }
        } catch (RegraNegocioException ex) {
            Mensagens.erro(this, ex);
        }
    }

    private void aceitar(Corrida c) throws RegraNegocioException {
        c.verificarPodeAceitar();
        c.aceitar((Motorista) buscaMotorista.getSelecionada());
        ouvinte.dadosAlterados("Corrida #" + c.getId() + " aceita por " + c.getMotorista().getNome() + ".");
    }

    private void avaliar(Corrida c) throws RegraNegocioException {
        c.verificarPodeAvaliar();

        JComboBox<Integer> cbNota = new JComboBox<Integer>();
        for (int n = 5; n >= 1; n--) {
            cbNota.addItem(n);
        }
        JTextField tfComentario = new JTextField(25);
        Formulario f = new Formulario();
        f.adicionar("Nota (1 a 5):", cbNota);
        f.adicionar("Comentário (opcional):", tfComentario);

        int resposta = JOptionPane.showConfirmDialog(this, f, "Avaliar motorista " + c.getMotorista().getNome(),
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (resposta == JOptionPane.OK_OPTION) {
            c.avaliar((Integer) cbNota.getSelectedItem(), tfComentario.getText());
            ouvinte.dadosAlterados("Avaliação registrada. Média de " + c.getMotorista().getNome() + ": "
                    + String.format("%.2f", c.getMotorista().getMediaAvaliacoes()));
        }
    }
}
