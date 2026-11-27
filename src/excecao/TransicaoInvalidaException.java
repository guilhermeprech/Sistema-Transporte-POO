package excecao;

import modelo.StatusCorrida;

public class TransicaoInvalidaException extends RegraNegocioException {
    private final StatusCorrida atual;
    private final StatusCorrida destino;

    public TransicaoInvalidaException(StatusCorrida atual, StatusCorrida destino) {
        super("Transição inválida: a corrida está " + atual.getDescricao().toLowerCase()
                + " e não pode ir para " + destino.getDescricao().toLowerCase() + ".");
        this.atual = atual;
        this.destino = destino;
    }

    public StatusCorrida getAtual() {
        return atual;
    }

    public StatusCorrida getDestino() {
        return destino;
    }
}
