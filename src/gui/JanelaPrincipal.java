package gui;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;

import excecao.ErroGravacaoException;
import excecao.ErroLeituraException;
import modelo.Empresa;
import persistencia.RepositorioArquivo;

public class JanelaPrincipal extends JFrame implements AlteracaoListener {
    private Empresa empresa;
    private RepositorioArquivo repositorio;
    private List<PainelAtualizavel> paineis = new ArrayList<PainelAtualizavel>();

    public JanelaPrincipal() {
        super("Transporte App - Trabalho T2 de POO");

        repositorio = new RepositorioArquivo();
        empresa = carregarDados();

        PainelCorridas pCorridas = new PainelCorridas(empresa, this);
        PainelSolicitarCorrida pSolicitar = new PainelSolicitarCorrida(empresa, this);
        PainelCadastros pCadastros = new PainelCadastros(empresa, this);
        PainelConsultas pConsultas = new PainelConsultas(empresa);
        paineis.add(pCorridas);
        paineis.add(pSolicitar);
        paineis.add(pCadastros);
        paineis.add(pConsultas);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Corridas", pCorridas);
        abas.addTab("Solicitar corrida", pSolicitar);
        abas.addTab("Cadastros", pCadastros);
        abas.addTab("Consultas", pConsultas);
        this.getContentPane().add(abas);

        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                salvar();
                dispose();
                System.exit(0);
            }
        });

        atualizarPaineis();
        salvar();

        this.setSize(1200, 780);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private Empresa carregarDados() {
        try {
            return repositorio.carregar();
        } catch (ErroLeituraException e) {
            int resposta = JOptionPane.showConfirmDialog(null,
                    e.getMessage() + "\n\nDeseja iniciar com dados vazios?",
                    "Erro ao carregar os dados", JOptionPane.YES_NO_OPTION, JOptionPane.ERROR_MESSAGE);
            if (resposta != JOptionPane.YES_OPTION) {
                System.exit(1);
            }
            return new Empresa();
        }
    }

    @Override
    public void dadosAlterados(String mensagem) {
        salvar();
        atualizarPaineis();
        Mensagens.info(this, mensagem);
    }

    private void atualizarPaineis() {
        for (PainelAtualizavel p : paineis) {
            p.atualizar();
        }
    }

    private void salvar() {
        try {
            repositorio.salvar(empresa);
        } catch (ErroGravacaoException e) {
            Mensagens.erro(this, e);
        }
    }
}
