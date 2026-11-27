package modelo;

import java.io.Serializable;

import excecao.AvaliacaoInvalidaException;
import excecao.CategoriaIncompativelException;
import excecao.DadosInvalidosException;
import excecao.MotoristaIndisponivelException;
import excecao.TransicaoInvalidaException;
import excecao.ValorIndefinidoException;

public class Corrida implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final Passageiro passageiro;
    private final String origem;
    private final String destino;
    private final double distanciaKm;
    private final CategoriaCorrida categoria;
    private final FormaPagamento formaPagamento;

    private Motorista motorista;
    private StatusCorrida status;
    private Avaliacao avaliacao;

    Corrida(int id, Passageiro passageiro, String origem, String destino,
            double distanciaKm, CategoriaCorrida categoria, FormaPagamento formaPagamento)
            throws DadosInvalidosException {
        if (passageiro == null) {
            throw new DadosInvalidosException("passageiro", "Selecione o passageiro.");
        }
        if (categoria == null) {
            throw new DadosInvalidosException("categoria", "Selecione a categoria.");
        }
        if (formaPagamento == null) {
            throw new DadosInvalidosException("pagamento", "Selecione a forma de pagamento.");
        }
        this.origem = Validador.obrigatorio("origem", origem);
        this.destino = Validador.obrigatorio("destino", destino);
        if (this.origem.equalsIgnoreCase(this.destino)) {
            throw new DadosInvalidosException("destino", "Origem e destino não podem ser iguais.");
        }
        if (distanciaKm <= 0) {
            throw new DadosInvalidosException("distância", "A distância deve ser maior que zero.");
        }
        this.id = id;
        this.passageiro = passageiro;
        this.distanciaKm = distanciaKm;
        this.categoria = categoria;
        this.formaPagamento = formaPagamento;
        this.status = StatusCorrida.SOLICITADA;
    }

    public void aceitar(Motorista motorista) throws TransicaoInvalidaException,
            CategoriaIncompativelException, MotoristaIndisponivelException, DadosInvalidosException {
        if (motorista == null) {
            throw new DadosInvalidosException("motorista", "Selecione o motorista.");
        }
        validarTransicao(StatusCorrida.ACEITA);
        if (!categoria.aceita(motorista.getVeiculo())) {
            throw new CategoriaIncompativelException(motorista.getVeiculo().toString(), categoria.getNome());
        }
        motorista.ocupar();
        this.motorista = motorista;
        this.status = StatusCorrida.ACEITA;
    }

    public void iniciar() throws TransicaoInvalidaException {
        validarTransicao(StatusCorrida.EM_ANDAMENTO);
        this.status = StatusCorrida.EM_ANDAMENTO;
    }

    public void finalizar() throws TransicaoInvalidaException {
        validarTransicao(StatusCorrida.FINALIZADA);
        this.status = StatusCorrida.FINALIZADA;
        motorista.liberar();
    }

    public void cancelar() throws TransicaoInvalidaException {
        validarTransicao(StatusCorrida.CANCELADA);
        this.status = StatusCorrida.CANCELADA;
        if (motorista != null) {
            motorista.liberar();
        }
    }

    public void alterarStatus(StatusCorrida novo) throws TransicaoInvalidaException {
        switch (novo) {
            case EM_ANDAMENTO:
                iniciar();
                break;
            case FINALIZADA:
                finalizar();
                break;
            case CANCELADA:
                cancelar();
                break;
            default:
                throw new TransicaoInvalidaException(status, novo);
        }
    }

    public void avaliar(int nota, String comentario) throws AvaliacaoInvalidaException {
        verificarPodeAvaliar();
        Avaliacao nova = new Avaliacao(nota, comentario);
        this.avaliacao = nova;
        motorista.receberAvaliacao(nova);
    }

    public void verificarPodeAvaliar() throws AvaliacaoInvalidaException {
        if (status != StatusCorrida.FINALIZADA) {
            throw new AvaliacaoInvalidaException("Só é possível avaliar uma corrida finalizada (a corrida #"
                    + id + " está " + status.getDescricao().toLowerCase() + ").");
        }
        if (avaliacao != null) {
            throw new AvaliacaoInvalidaException("A corrida #" + id + " já foi avaliada.");
        }
    }

    public void verificarPodeAceitar() throws TransicaoInvalidaException {
        validarTransicao(StatusCorrida.ACEITA);
    }

    private void validarTransicao(StatusCorrida destino) throws TransicaoInvalidaException {
        if (!status.podeIrPara(destino)) {
            throw new TransicaoInvalidaException(status, destino);
        }
    }

    public boolean temValor() {
        return motorista != null;
    }

    public double calcularValorBase() throws ValorIndefinidoException {
        if (motorista == null) {
            throw new ValorIndefinidoException(id);
        }
        return motorista.getVeiculo().calcularTarifaBase(distanciaKm);
    }

    public double calcularValorComCategoria() throws ValorIndefinidoException {
        return categoria.aplicar(calcularValorBase());
    }

    public double calcularValorFinal() throws ValorIndefinidoException {
        return formaPagamento.aplicar(calcularValorComCategoria());
    }

    public int getId() {
        return id;
    }

    public Passageiro getPassageiro() {
        return passageiro;
    }

    public Motorista getMotorista() {
        return motorista;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public CategoriaCorrida getCategoria() {
        return categoria;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public StatusCorrida getStatus() {
        return status;
    }

    public Avaliacao getAvaliacao() {
        return avaliacao;
    }

    @Override
    public String toString() {
        return "#" + id + " " + passageiro.getNome() + ": " + origem + " -> " + destino
                + " [" + status.getDescricao() + "]";
    }
}
