package modelo;

public enum StatusCorrida {
    SOLICITADA("Solicitada"),
    ACEITA("Aceita"),
    EM_ANDAMENTO("Em andamento"),
    FINALIZADA("Finalizada"),
    CANCELADA("Cancelada");

    private final String descricao;

    StatusCorrida(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean podeIrPara(StatusCorrida destino) {
        switch (this) {
            case SOLICITADA:
                return destino == ACEITA || destino == CANCELADA;
            case ACEITA:
                return destino == EM_ANDAMENTO || destino == CANCELADA;
            case EM_ANDAMENTO:
                return destino == FINALIZADA;
            default:
                return false;
        }
    }
}
