package modelo;

import java.io.Serializable;

import excecao.DadosInvalidosException;

public abstract class Veiculo implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String placa;
    private final String modelo;

    protected Veiculo(String placa, String modelo) throws DadosInvalidosException {
        this.placa = Validador.placa(placa);
        this.modelo = Validador.obrigatorio("modelo", modelo);
    }

    public abstract double calcularTarifaBase(double distanciaKm);

    public abstract String getTipo();

    public abstract int getNivelConforto();

    public boolean contem(String trecho) {
        return Validador.contemTexto(modelo, trecho)
                || Validador.contemTexto(placa, trecho)
                || Validador.contemTexto(getTipo(), trecho);
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    @Override
    public String toString() {
        return getTipo() + " " + modelo + " [" + placa + "]";
    }
}
