package modelo;

public class Conforto implements CategoriaCorrida {
    private static final long serialVersionUID = 1L;

    @Override
    public String getNome() {
        return "Conforto";
    }

    @Override
    public String getDescricao() {
        return "Conforto (+20%)";
    }

    @Override
    public double aplicar(double valor) {
        return valor * 1.20;
    }

    @Override
    public int getNivelMinimo() {
        return 2;
    }

    @Override
    public String toString() {
        return getDescricao();
    }
}
