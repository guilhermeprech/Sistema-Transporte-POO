package excecao;

public class PlacaDuplicadaException extends RegraNegocioException {
    private final String placa;

    public PlacaDuplicadaException(String placa) {
        super("Já existe um veículo com a placa " + placa + ".");
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }
}
