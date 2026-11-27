package modelo;

import java.io.Serializable;

public interface CategoriaCorrida extends Serializable {
    String getNome();

    String getDescricao();

    double aplicar(double valor);

    int getNivelMinimo();

    default boolean aceita(Veiculo veiculo) {
        return veiculo.getNivelConforto() >= getNivelMinimo();
    }
}
