package excecao;

public class ValorIndefinidoException extends RegraNegocioException {
    public ValorIndefinidoException(int idCorrida) {
        super("O valor da corrida #" + idCorrida + " depende do veículo do motorista, que ainda não foi definido.");
    }
}
