package modelo;

import excecao.DadosInvalidosException;

public enum TipoVeiculo {
    CARRO("Carro"),
    MOTO("Moto"),
    VAN("Van");

    private final String descricao;

    TipoVeiculo(String descricao) {
        this.descricao = descricao;
    }

    public Veiculo criar(String placa, String modelo) throws DadosInvalidosException {
        switch (this) {
            case CARRO:
                return new Carro(placa, modelo);
            case MOTO:
                return new Moto(placa, modelo);
            default:
                return new Van(placa, modelo);
        }
    }

    @Override
    public String toString() {
        return descricao;
    }
}
