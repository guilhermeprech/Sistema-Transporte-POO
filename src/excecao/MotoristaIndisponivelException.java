package excecao;

public class MotoristaIndisponivelException extends RegraNegocioException {
    private final String nomeMotorista;

    public MotoristaIndisponivelException(String nomeMotorista, String motivo) {
        super("Motorista " + nomeMotorista + ": " + motivo);
        this.nomeMotorista = nomeMotorista;
    }

    public String getNomeMotorista() {
        return nomeMotorista;
    }
}
