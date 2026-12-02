import java.util.ArrayList;
import java.util.List;

public class Kit implements Produto {

    private int id;
    private String nome;
    private String descricao;
    private List<Produto> produtos;

    public Kit(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.produtos = new ArrayList<>();
    }

    @Override
    public int getId() {
        return id;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void removerProduto(Produto produto) {
        produtos.remove(produto);
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public String detalharProduto(int id) {
        for (Produto produto : produtos) {
            if (produto.getId() == id) {
                return produto.toString();
            }
            if (produto instanceof Kit) {
                String detalhe = ((Kit) produto).detalharProduto(id);
                if (detalhe != null) {
                    return detalhe;
                }
            }
        }
        return null;
    }

    @Override
    public double calculaPreco() {
        double total = 0;
        for (Produto produto : produtos) {
            total += produto.calculaPreco();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder composicao = new StringBuilder();
        composicao.append("Kit {id: ").append(id)
                .append(", nome: '").append(nome)
                .append("', descricao: '").append(descricao)
                .append("', preco: ").append(calculaPreco())
                .append(", produtos=[");
        for (int i = 0; i < produtos.size(); i++) {
            composicao.append(produtos.get(i).toString());
            if (i < produtos.size() - 1) {
                composicao.append(", ");
            }
        }
        composicao.append("]}");
        return composicao.toString();
    }
}
