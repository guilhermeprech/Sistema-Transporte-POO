package modelo;

import java.io.Serializable;

public interface FormaPagamento extends Serializable {
    String getNome();

    String getDescricao();

    double aplicar(double valor);
}
