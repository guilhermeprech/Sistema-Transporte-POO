package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import excecao.DadosInvalidosException;
import excecao.RegraNegocioException;
import modelo.CategoriaCorrida;
import modelo.Corrida;
import modelo.Empresa;
import modelo.FormaPagamento;
import modelo.Passageiro;
import modelo.Pessoa;

public class PainelSolicitarCorrida extends JPanel implements PainelAtualizavel, ActionListener {
    private Empresa empresa;
    private AlteracaoListener ouvinte;

    private CampoBuscaPessoa buscaPassageiro;
    private JTextField tfOrigem, tfDestino, tfDistancia;
    private JComboBox<CategoriaCorrida> cbCategoria;
    private JComboBox<FormaPagamento> cbPagamento;
    private JButton bSolicitar, bLimpar;

    public PainelSolicitarCorrida(Empresa empresa, AlteracaoListener ouvinte) {
        super(new BorderLayout());
        this.empresa = empresa;
        this.ouvinte = ouvinte;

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

        tfOrigem = new JTextField(25);
        tfDestino = new JTextField(25);
        tfDistancia = new JTextField(8);
        cbCategoria = new JComboBox<CategoriaCorrida>();
        for (CategoriaCorrida c : empresa.getCategorias()) {
            cbCategoria.addItem(c);
        }
        cbPagamento = new JComboBox<FormaPagamento>();
        for (FormaPagamento f : empresa.getFormasPagamento()) {
            cbPagamento.addItem(f);
        }
        bSolicitar = new JButton("Solicitar corrida");
        bSolicitar.addActionListener(this);
        bLimpar = new JButton("Limpar");
        bLimpar.addActionListener(this);

        Formulario f = new Formulario();
        f.adicionar("Passageiro:", buscaPassageiro);
        f.adicionar("Origem:", tfOrigem);
        f.adicionar("Destino:", tfDestino);
        f.adicionar("Distância (km):", tfDistancia);
        f.adicionar("Categoria:", cbCategoria);
        f.adicionar("Pagamento:", cbPagamento);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botoes.add(bSolicitar);
        botoes.add(bLimpar);
        botoes.add(new JLabel("  O valor é calculado quando um motorista aceitar (depende do veículo)."));

        JPanel conteudo = new JPanel(new BorderLayout(0, 10));
        conteudo.add(f, BorderLayout.CENTER);
        conteudo.add(botoes, BorderLayout.SOUTH);

        JPanel linha = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        linha.add(conteudo);
        add(linha, BorderLayout.NORTH);
    }

    @Override
    public void atualizar() {
        buscaPassageiro.atualizar();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bLimpar) {
            limpar();
        }
        if (e.getSource() == bSolicitar) {
            solicitar();
        }
    }

    private void solicitar() {
        try {
            Passageiro p = (Passageiro) buscaPassageiro.getSelecionada();
            if (p == null) {
                throw new DadosInvalidosException("passageiro", "Pesquise e selecione um passageiro.");
            }
            Corrida c = empresa.solicitarCorrida(p, tfOrigem.getText(), tfDestino.getText(), lerDistancia(),
                    (CategoriaCorrida) cbCategoria.getSelectedItem(),
                    (FormaPagamento) cbPagamento.getSelectedItem());
            limpar();
            ouvinte.dadosAlterados("Corrida #" + c.getId() + " solicitada para " + p.getNome()
                    + ". Aceite-a na aba Corridas.");
        } catch (RegraNegocioException ex) {
            Mensagens.erro(this, ex);
        }
    }

    private double lerDistancia() throws DadosInvalidosException {
        String texto = tfDistancia.getText().trim().replace(',', '.');
        if (texto.isEmpty()) {
            throw new DadosInvalidosException("distância", "Informe a distância em km.");
        }
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            throw new DadosInvalidosException("distância",
                    "Distância inválida: \"" + tfDistancia.getText() + "\". Use apenas números, ex.: 7,5");
        }
    }

    private void limpar() {
        buscaPassageiro.limpar();
        tfOrigem.setText("");
        tfDestino.setText("");
        tfDistancia.setText("");
        cbCategoria.setSelectedIndex(0);
        cbPagamento.setSelectedIndex(0);
    }
}
