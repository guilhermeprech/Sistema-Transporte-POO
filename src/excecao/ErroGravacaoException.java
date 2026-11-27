package excecao;

public class ErroGravacaoException extends PersistenciaException {
    public static final String MENSAGEM = "Ocorreu um erro salvando os dados";

    public ErroGravacaoException(String arquivo, Throwable causa) {
        super(MENSAGEM + " em " + arquivo + ": " + causa.getMessage(), causa);
    }
}
