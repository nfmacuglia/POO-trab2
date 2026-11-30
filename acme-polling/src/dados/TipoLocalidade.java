package dados;

public enum TipoLocalidade {

    NACIONAL("NACIONAL"),
    ESTADUAL("ESTADUAL"),
    MUNICIPAL("MUNICIPAL");

    private String descricao;

    private TipoLocalidade(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
