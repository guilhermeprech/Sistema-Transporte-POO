package modelo;

public class Pix implements FormaPagamento {
    private static final long serialVersionUID = 1L;

    @Override
    public String getNome() {
        return "Pix";
    }

    @Override
    public String getDescricao() {
        return "Pix (5% de desconto)";
    }

    @Override
    public double aplicar(double valor) {
        return valor * 0.95;
    }

    @Override
    public String toString() {
        return getDescricao();
    }
}
