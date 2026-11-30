import java.util.ArrayList;
import java.util.List;

public class Kit implements Produto {
    
    private List<Produto> produtos;
    private String nome;
    private String descricao;

    public Kit(String nome, String descricao) {
        this.produtos = new ArrayList<>();
        this.nome = nome;
        this.descricao = descricao;
    }

    @Override
    public double getPreco() {
        double precoTotal = 0;

        for (Produto produto : produtos) {
            precoTotal += produto.getPreco();
        }

        return precoTotal;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void removerProduto(Produto produto) {
        produtos.remove(produto);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    public List<Produto> consultarComposicao() {
        return new ArrayList<>(produtos);
    }
}
