package dados;

public enum SituacaoCandidato {

    PRE_CANDIDATO("Pré-candidato"),
    ELEGIVEL("Elegível"),
    INELEGIVEL("Inelegível"),
    REMOVIDO("Removido"),
    ELEITO("Eleito"),
    NAO_ELEITO("Não eleito");

    private String descricao;

    private SituacaoCandidato(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean podeTransicionarPara(SituacaoCandidato novaSituacao) {
        if (novaSituacao == null || novaSituacao == this) {
            return false;
        }

        if (this == PRE_CANDIDATO) {
            return novaSituacao == ELEGIVEL
                    || novaSituacao == INELEGIVEL
                    || novaSituacao == REMOVIDO;
        }

        if (this == INELEGIVEL) {
            return novaSituacao == ELEGIVEL
                    || novaSituacao == REMOVIDO;
        }

        if (this == ELEGIVEL) {
            return novaSituacao == INELEGIVEL
                    || novaSituacao == ELEITO
                    || novaSituacao == NAO_ELEITO;
        }

        return false;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
