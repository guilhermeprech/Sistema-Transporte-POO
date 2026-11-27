package modelo;

import excecao.DadosInvalidosException;

public class Carro extends Veiculo {
    private static final double TARIFA_FIXA = 5.00;
    private static final double VALOR_KM = 2.00;

    private static final long serialVersionUID = 1L;

    public Carro(String placa, String modelo) throws DadosInvalidosException {
        super(placa, modelo);
    }

    @Override
    public double calcularTarifaBase(double distanciaKm) {
        return TARIFA_FIXA + VALOR_KM * distanciaKm;
    }

    @Override
    public String getTipo() {
        return "Carro";
    }

    @Override
    public int getNivelConforto() {
        return 3;
    }
}
