package modelo;

import excecao.DadosInvalidosException;

public class Van extends Veiculo {
    private static final double TARIFA_FIXA = 8.00;
    private static final double VALOR_KM = 3.00;

    private static final long serialVersionUID = 1L;

    public Van(String placa, String modelo) throws DadosInvalidosException {
        super(placa, modelo);
    }

    @Override
    public double calcularTarifaBase(double distanciaKm) {
        return TARIFA_FIXA + VALOR_KM * distanciaKm;
    }

    @Override
    public String getTipo() {
        return "Van";
    }

    @Override
    public int getNivelConforto() {
        return 2;
    }
}
