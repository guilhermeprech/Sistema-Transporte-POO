package excecao;

public class CpfDuplicadoException extends RegraNegocioException {
    private final String cpf;

    public CpfDuplicadoException(String cpf) {
        super("Já existe alguém cadastrado com o CPF " + cpf + ".");
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }
}
