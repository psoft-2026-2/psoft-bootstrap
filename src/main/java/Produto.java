public class Produto implements Item {

    private final String id;
    private final String nome;
    private final String descricao;
    private final double preco;

    public Produto(String id, String nome, String descricao, double preco) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("O ID deve ser informado.");
        }

        if (!Double.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException("O preço deve ser válido e não negativo.");
        }

        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public double calcularPreco() {
        return preco;
    }

    @Override
    public String consultarInformacoes() {
        return String.format(
                "Produto: %s | ID: %s%nDescrição: %s%nPreço: R$ %.2f",
                nome, id, descricao, preco
        );
    }
}
