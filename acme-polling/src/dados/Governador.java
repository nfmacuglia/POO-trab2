package dados;

import excecoes.DadosInvalidosException;

public class Governador extends Candidato {

    private static final long serialVersionUID = 1L;

    private String escolaridade;

    public Governador(int numero, String nome, Partido partido, Localidade localidade, String escolaridade)
            throws DadosInvalidosException {
        super(numero, nome, partido, localidade);

        if (escolaridade == null || escolaridade.trim().isEmpty()) {
            throw new DadosInvalidosException("A escolaridade do candidato deve ser informada.");
        }

        this.escolaridade = escolaridade.trim();
    }

    public String getEscolaridade() {
        return escolaridade;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " - " + escolaridade;
    }
}
