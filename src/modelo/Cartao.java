package modelo;

public class Cartao implements FormaPagamento {
    private static final long serialVersionUID = 1L;

    @Override
    public String getNome() {
        return "Cartão";
    }

    @Override
    public String getDescricao() {
        return "Cartão (3% de acréscimo)";
    }

    @Override
    public double aplicar(double valor) {
        return valor * 1.03;
    }

    @Override
    public String toString() {
        return getDescricao();
    }
}
