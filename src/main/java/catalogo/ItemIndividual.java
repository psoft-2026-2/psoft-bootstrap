package catalogo;

public class ItemIndividual implements ItemVenda {

    private final String nome;
    private final String descricao;
    private final double preco;

    public ItemIndividual(String nome, String descricao, double preco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do item não pode ser vazio.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo.");
        }
        this.nome = nome;
        this.descricao = descricao == null ? "" : descricao;
        this.preco = preco;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    @Override
    public String exibir(int nivel) {
        return "  ".repeat(nivel) + "- " + nome + " (" + descricao + ") "
                + String.format("R$ %.2f", preco);
    }

    @Override
    public String toString() {
        return exibir(0);
    }
}
