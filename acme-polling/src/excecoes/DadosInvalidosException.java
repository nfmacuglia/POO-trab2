package excecoes;

public class DadosInvalidosException extends CadastroException {

    private static final long serialVersionUID = 1L;

    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}