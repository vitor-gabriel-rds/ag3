package enums;

public enum Banco {
    ITAUBANK("341", "Itaú Unibanco"),
    BRADESTOP("237", "Bradesco S.A."),
    NUBANKING("260", "Nu Pagamentos S.A.");

    private final String codigo;
    private final String nomeExibicao;

    private Banco(String codigo, String nomeExibicao) {
        this.codigo = codigo;
        this.nomeExibicao = nomeExibicao;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNomeExibicao() {
        return nomeExibicao;
    }
}