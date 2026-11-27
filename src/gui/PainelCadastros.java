package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;

import excecao.RegraNegocioException;
import modelo.Empresa;
import modelo.Motorista;
import modelo.Passageiro;
import modelo.TipoVeiculo;
import modelo.Veiculo;

public class PainelCadastros extends JPanel implements PainelAtualizavel, ActionListener {
    private Empresa empresa;
    private AlteracaoListener ouvinte;

    private JTextField tfPasNome, tfPasCpf, tfPasTelefone;
    private JButton bCadastrarPassageiro;

    private JComboBox<TipoVeiculo> cbTipoVeiculo;
    private JTextField tfPlaca, tfModelo;
    private JButton bCadastrarVeiculo;

    private JTextField tfMotNome, tfMotCpf, tfMotTelefone, tfCnh, tfBuscaVeiculo;
    private JComboBox<Veiculo> cbVeiculo;
    private JCheckBox chkDisponivel;
    private JButton bCadastrarMotorista;

    public PainelCadastros(Empresa empresa, AlteracaoListener ouvinte) {
        super(new BorderLayout());
        this.empresa = empresa;
        this.ouvinte = ouvinte;

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Passageiro", montarPassageiro());
        abas.addTab("Veículo", montarVeiculo());
        abas.addTab("Motorista", montarMotorista());
        add(abas, BorderLayout.CENTER);
    }

    private JPanel montarPassageiro() {
        tfPasNome = new JTextField(25);
        tfPasCpf = new JTextField(14);
        tfPasTelefone = new JTextField(14);
        bCadastrarPassageiro = new JButton("Cadastrar passageiro");
        bCadastrarPassageiro.addActionListener(this);

        Formulario f = new Formulario();
        f.adicionar("Nome:", tfPasNome);
        f.adicionar("CPF:", tfPasCpf);
        f.adicionar("Telefone:", tfPasTelefone);
        f.adicionar("", bCadastrarPassageiro);
        return alinharNoTopo(f);
    }

    private JPanel montarVeiculo() {
        cbTipoVeiculo = new JComboBox<TipoVeiculo>();
        cbTipoVeiculo.addItem(TipoVeiculo.CARRO);
        cbTipoVeiculo.addItem(TipoVeiculo.MOTO);
        cbTipoVeiculo.addItem(TipoVeiculo.VAN);
        tfPlaca = new JTextField(10);
        tfModelo = new JTextField(20);
        bCadastrarVeiculo = new JButton("Cadastrar veículo");
        bCadastrarVeiculo.addActionListener(this);

        Formulario f = new Formulario();
        f.adicionar("Tipo:", cbTipoVeiculo);
        f.adicionar("Placa:", tfPlaca);
        f.adicionar("Modelo:", tfModelo);
        f.adicionar("", bCadastrarVeiculo);

        JPanel p = alinharNoTopo(f);
        p.add(new JLabel("   Moto atende só Econômica  |  Van atende Econômica e Conforto  |  Carro atende todas"),
                BorderLayout.CENTER);
        return p;
    }

    private JPanel montarMotorista() {
        tfMotNome = new JTextField(25);
        tfMotCpf = new JTextField(14);
        tfMotTelefone = new JTextField(14);
        tfCnh = new JTextField(14);
        chkDisponivel = new JCheckBox("Disponível para corridas", true);
        bCadastrarMotorista = new JButton("Cadastrar motorista");
        bCadastrarMotorista.addActionListener(this);

        tfBuscaVeiculo = new JTextField(10);
        cbVeiculo = new JComboBox<Veiculo>();
        cbVeiculo.setPreferredSize(new Dimension(260, 26));
        tfBuscaVeiculo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                atualizarVeiculos();
            }
        });
        JPanel buscaVeiculo = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        buscaVeiculo.add(new JLabel("Pesquisar:"));
        buscaVeiculo.add(tfBuscaVeiculo);
        buscaVeiculo.add(cbVeiculo);

        Formulario f = new Formulario();
        f.adicionar("Nome:", tfMotNome);
        f.adicionar("CPF:", tfMotCpf);
        f.adicionar("Telefone:", tfMotTelefone);
        f.adicionar("CNH:", tfCnh);
        f.adicionar("Veículo livre:", buscaVeiculo);
        f.adicionar("", chkDisponivel);
        f.adicionar("", bCadastrarMotorista);
        return alinharNoTopo(f);
    }

    private JPanel alinharNoTopo(JPanel conteudo) {
        JPanel linha = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        linha.add(conteudo);
        JPanel p = new JPanel(new BorderLayout());
        p.add(linha, BorderLayout.NORTH);
        return p;
    }

    private void atualizarVeiculos() {
        cbVeiculo.removeAllItems();
        for (Veiculo v : empresa.buscarVeiculosLivres(tfBuscaVeiculo.getText())) {
            cbVeiculo.addItem(v);
        }
    }

    @Override
    public void atualizar() {
        atualizarVeiculos();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == bCadastrarPassageiro) {
                cadastrarPassageiro();
            }
            if (e.getSource() == bCadastrarVeiculo) {
                cadastrarVeiculo();
            }
            if (e.getSource() == bCadastrarMotorista) {
                cadastrarMotorista();
            }
        } catch (RegraNegocioException ex) {
            Mensagens.erro(this, ex);
        }
    }

    private void cadastrarPassageiro() throws RegraNegocioException {
        Passageiro p = new Passageiro(tfPasNome.getText(), tfPasCpf.getText(), tfPasTelefone.getText());
        empresa.cadastrarPassageiro(p);
        tfPasNome.setText("");
        tfPasCpf.setText("");
        tfPasTelefone.setText("");
        ouvinte.dadosAlterados("Passageiro cadastrado: " + p);
    }

    private void cadastrarVeiculo() throws RegraNegocioException {
        TipoVeiculo tipo = (TipoVeiculo) cbTipoVeiculo.getSelectedItem();
        Veiculo v = tipo.criar(tfPlaca.getText(), tfModelo.getText());
        empresa.cadastrarVeiculo(v);
        tfPlaca.setText("");
        tfModelo.setText("");
        ouvinte.dadosAlterados("Veículo cadastrado: " + v);
    }

    private void cadastrarMotorista() throws RegraNegocioException {
        Veiculo veiculo = (Veiculo) cbVeiculo.getSelectedItem();
        Motorista m = new Motorista(tfMotNome.getText(), tfMotCpf.getText(), tfMotTelefone.getText(),
                tfCnh.getText(), veiculo, chkDisponivel.isSelected());
        empresa.cadastrarMotorista(m);
        tfMotNome.setText("");
        tfMotCpf.setText("");
        tfMotTelefone.setText("");
        tfCnh.setText("");
        tfBuscaVeiculo.setText("");
        ouvinte.dadosAlterados("Motorista cadastrado: " + m);
    }
}
