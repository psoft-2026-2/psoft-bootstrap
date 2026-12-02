
import java.util.ArrayList;
import java.util.List;

public class Kit implements Produto {

    private final String nome;
    private String descricao;
    private List<Produto> produtos;

    public Kit(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.produtos = new ArrayList<>();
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
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void removerProduto(Produto produto) {
        produtos.remove(produto);
    }

    public String consultarComposicao() {
        String saida = "";
        for (Produto produto : produtos) {
            if (produto instanceof Kit) {
                saida += ((Kit) produto).consultarComposicao();
            } else {
                saida += " - " + produto.getNome() + "\n";
            }
        }
        return saida;
    }

    @Override
    public double getPreco() {
        double precoTotal = 0.0;
        for (Produto produto : produtos) {
            precoTotal += produto.getPreco();
        }
        return precoTotal;
    }
    
}
