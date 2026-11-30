package dados;

import java.util.Locale;

import excecoes.DadosInvalidosException;

public class Presidente extends Candidato {

    private static final long serialVersionUID = 1L;

    private double patrimonio;

    public Presidente(int numero, String nome, Partido partido, Localidade localidade, double patrimonio)
            throws DadosInvalidosException {
        super(numero, nome, partido, localidade);

        if (patrimonio < 0) {
            throw new DadosInvalidosException("O patrimônio do candidato não pode ser negativo.");
        }

        this.patrimonio = patrimonio;
    }

    public double getPatrimonio() {
        return patrimonio;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " - " + String.format(Locale.US, "%.2f", patrimonio);
    }
}
