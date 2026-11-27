package excecao;

public class ErroLeituraException extends PersistenciaException {
    public static final String MENSAGEM = "Ocorreu um erro lendo os dados";

    public ErroLeituraException(String arquivo, Throwable causa) {
        super(MENSAGEM + " de " + arquivo + ": " + causa.getMessage(), causa);
    }
}
