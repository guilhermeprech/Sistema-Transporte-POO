package modelo;

public class Economica implements CategoriaCorrida {
    private static final long serialVersionUID = 1L;

    @Override
    public String getNome() {
        return "Econômica";
    }

    @Override
    public String getDescricao() {
        return "Econômica (sem acréscimo)";
    }

    @Override
    public double aplicar(double valor) {
        return valor;
    }

    @Override
    public int getNivelMinimo() {
        return 1;
    }

    @Override
    public String toString() {
        return getDescricao();
    }
}
