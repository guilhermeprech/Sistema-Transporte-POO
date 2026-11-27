package excecao;

public class CategoriaIncompativelException extends RegraNegocioException {
    public CategoriaIncompativelException(String veiculo, String categoria) {
        super("O veículo " + veiculo + " não é compatível com a categoria " + categoria + ".");
    }
}
