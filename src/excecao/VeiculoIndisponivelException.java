package excecao;

public class VeiculoIndisponivelException extends RegraNegocioException {
    private final String placa;

    public VeiculoIndisponivelException(String placa) {
        super("O veículo de placa " + placa + " não existe ou já está associado a outro motorista.");
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }
}
