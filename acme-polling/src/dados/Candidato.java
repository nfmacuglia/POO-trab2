package dados;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.EnumSet;

import excecoes.DadosInvalidosException;

public abstract class Candidato implements Serializable {

    private static final long serialVersionUID = 1L;

    private int numero;
    private String nome;
    private Partido partido;
    private Localidade localidade;
    private SituacaoCandidato situacao;

    public Candidato(int numero, String nome, Partido partido, Localidade localidade) throws DadosInvalidosException {
        if (numero <= 0) {
            throw new DadosInvalidosException("O número do candidato deve ser um inteiro positivo.");
        }

        if (nome == null || nome.trim().isEmpty()) {
            throw new DadosInvalidosException("O nome do candidato deve ser informado.");
        }

        if (partido == null) {
            throw new DadosInvalidosException("O partido do candidato deve ser informado.");
        }

        if (localidade == null) {
            throw new DadosInvalidosException("A localidade do candidato deve ser informada.");
        }

        this.numero = numero;
        this.nome = nome.trim();
        this.partido = partido;
        this.localidade = localidade;
        this.situacao = SituacaoCandidato.PRE_CANDIDATO;
    }

    public int getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    public Partido getPartido() {
        return partido;
    }

    public Localidade getLocalidade() {
        return localidade;
    }

    public SituacaoCandidato getSituacao() {
        return situacao;
    }

    public boolean podeAlterarSituacaoPara(SituacaoCandidato novaSituacao) {
        return situacao.podeTransicionarPara(novaSituacao);
    }

    public ArrayList<SituacaoCandidato> getSituacoesPossiveis() {
        ArrayList<SituacaoCandidato> possiveis = new ArrayList<>();

        for (SituacaoCandidato destino : EnumSet.allOf(SituacaoCandidato.class)) {
            if (situacao.podeTransicionarPara(destino)) {
                possiveis.add(destino);
            }
        }

        return possiveis;
    }

    public void alterarSituacao(SituacaoCandidato novaSituacao) throws DadosInvalidosException {
        if (novaSituacao == null) {
            throw new DadosInvalidosException("A nova situação do candidato deve ser informada.");
        }

        if (!situacao.podeTransicionarPara(novaSituacao)) {
            throw new DadosInvalidosException(
                    "Não é permitido alterar a situação de " + situacao.getDescricao()
                            + " para " + novaSituacao.getDescricao() + ".");
        }

        this.situacao = novaSituacao;
    }

    public void setSituacao(SituacaoCandidato novaSituacao) throws DadosInvalidosException {
        alterarSituacao(novaSituacao);
    }

    public void remover() throws DadosInvalidosException {
        if (situacao == SituacaoCandidato.REMOVIDO) {
            throw new DadosInvalidosException("O candidato já foi removido do sistema.");
        }

        if (!situacao.podeTransicionarPara(SituacaoCandidato.REMOVIDO)) {
            throw new DadosInvalidosException(
                    "O candidato na situação " + situacao.getDescricao() + " não pode ser removido.");
        }

        this.situacao = SituacaoCandidato.REMOVIDO;
    }

    public boolean isElegivel() {
        return situacao == SituacaoCandidato.ELEGIVEL;
    }

    public boolean isRemovido() {
        return situacao == SituacaoCandidato.REMOVIDO;
    }

    public String getDescricao() {
        return numero + " - " + nome + " - " + partido.getDescricao() + " - "
                + localidade.getDescricao() + " - " + situacao.getDescricao();
    }

    @Override
    public String toString() {
        return getDescricao();
    }
}
