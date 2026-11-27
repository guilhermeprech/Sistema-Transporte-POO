package modelo;

public class Premium implements CategoriaCorrida {
    private static final long serialVersionUID = 1L;

    @Override
    public String getNome() {
        return "Premium";
    }

    @Override
    public String getDescricao() {
        return "Premium (+50%)";
    }

    @Override
    public double aplicar(double valor) {
        return valor * 1.50;
    }

    @Override
    public int getNivelMinimo() {
        return 3;
    }

    @Override
    public String toString() {
        return getDescricao();
    }
}
