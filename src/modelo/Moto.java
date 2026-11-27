package modelo;

import excecao.DadosInvalidosException;

public class Moto extends Veiculo {
    private static final double TARIFA_FIXA = 3.00;
    private static final double VALOR_KM = 1.50;

    private static final long serialVersionUID = 1L;

    public Moto(String placa, String modelo) throws DadosInvalidosException {
        super(placa, modelo);
    }

    @Override
    public double calcularTarifaBase(double distanciaKm) {
        return TARIFA_FIXA + VALOR_KM * distanciaKm;
    }

    @Override
    public String getTipo() {
        return "Moto";
    }

    @Override
    public int getNivelConforto() {
        return 1;
    }
}
