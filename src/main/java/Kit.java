import java.util.ArrayList;
import java.util.List;

public class Kit implements Produto {

    private String nome;
    private String descricao;
    private List<Produto> produtos;

    public Kit(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.produtos = new ArrayList<>();
    }

    public void addProduto(Produto produto) {
        this.produtos.add(produto);
    }

    public void removerProduto(Produto produto) {
        this.produtos.remove(produto);
    }

    public List<Produto> consultar() {
        return new ArrayList<>(this.produtos);
    }

    public Produto consultarProduto(Produto produto) {
        int indice = this.produtos.indexOf(produto);

        if (indice == -1) {
            throw new IllegalArgumentException("Produto não encontrado");
        }

        return this.produtos.get(indice);
    }

    public Double consultarPreco(Produto produto) {
        return consultarProduto(produto).consultarPreco();
    }

    @Override
    public String getNome() {
        return this.nome;
    }

    @Override
    public String getDescricao() {
        return this.descricao;
    }

    @Override
    public Double consultarPreco() {
        double total = 0.0;

        for (Produto produto : this.produtos) {
            total += produto.consultarPreco();
        }

        return total;
    }
}