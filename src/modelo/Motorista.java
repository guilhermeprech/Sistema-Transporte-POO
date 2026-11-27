package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import excecao.DadosInvalidosException;
import excecao.MotoristaIndisponivelException;

public class Motorista extends Pessoa {
    private static final long serialVersionUID = 1L;

    private final String cnh;
    private final Veiculo veiculo;
    private boolean disponivel;
    private final List<Avaliacao> avaliacoes = new ArrayList<>();

    public Motorista(String nome, String cpf, String telefone, String cnh,
            Veiculo veiculo, boolean disponivel) throws DadosInvalidosException {
        super(nome, cpf, telefone);
        this.cnh = Validador.digitos("CNH", cnh, 11, 11);
        if (veiculo == null) {
            throw new DadosInvalidosException("veículo", "Selecione o veículo do motorista.");
        }
        this.veiculo = veiculo;
        this.disponivel = disponivel;
    }

    public String getCnh() {
        return cnh;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    void ocupar() throws MotoristaIndisponivelException {
        if (!disponivel) {
            throw new MotoristaIndisponivelException(getNome(), "não está disponível.");
        }
        disponivel = false;
    }

    void liberar() {
        disponivel = true;
    }

    void receberAvaliacao(Avaliacao avaliacao) {
        avaliacoes.add(avaliacao);
    }

    public List<Avaliacao> getAvaliacoes() {
        return Collections.unmodifiableList(avaliacoes);
    }

    public double getMediaAvaliacoes() {
        if (avaliacoes.isEmpty()) {
            return 0.0;
        }
        double soma = 0;
        for (Avaliacao a : avaliacoes) {
            soma += a.getNota();
        }
        return soma / avaliacoes.size();
    }

    public String getDescricaoCompleta() {
        String texto = getNome() + " - " + veiculo;
        if (!disponivel) {
            texto = texto + " (indisponível)";
        }
        return texto;
    }

    @Override
    public String toString() {
        return getDescricaoCompleta();
    }
}
