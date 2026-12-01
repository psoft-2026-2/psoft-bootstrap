public class ProdutoUnitario implements ElementoKitPromocional {

    private String nome;
    private String descricao;
    private double preco;

    public ProdutoUnitario(String nome, double preco, String descricao) {
        setNome(nome);
        setPreco(preco);
        setDescricao(descricao);
    }

    @Override
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("nome não pode ser nulo nem vazio");
        }
        this.nome = nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("descricao não pode ser nula nem vazia");
        }
        this.descricao = descricao;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("preco não pode ser negativo");
        }
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "ProdutoUnitario{nome='%s', preco=%.2f, descricao='%s'}"
                .formatted(nome, preco, descricao);
    }
}
