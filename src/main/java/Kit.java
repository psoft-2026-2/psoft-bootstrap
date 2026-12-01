
import java.util.ArrayList;
import java.util.List;

public class Kit extends Produto {

    private List<Produto> produtos;

    public Kit(String nome, String descricao) {
        super(nome, descricao);
        this.produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        if (produto == null || produto == this ||
            (produto instanceof Kit &&
             ((Kit) produto).contem(this))) {
            throw new IllegalArgumentException("Produto invalido");
        }

        this.produtos.add(produto);
    }

    public void removerProduto(Produto produto) {
        this.produtos.remove(produto);
    }

    public List<Produto> getProdutos() {
        return new ArrayList<>(this.produtos);
    }

    @Override
    public double getPreco() {
        double total = 0;

        for (Produto produto : this.produtos) {
            total += produto.getPreco();
        }

        return total;
    }

    private boolean contem(Produto alvo) {
        boolean encontrado = false;

        for (Produto produto : this.produtos) {
            if (produto == alvo ||
                (produto instanceof Kit &&
                 ((Kit) produto).contem(alvo))) {
                encontrado = true;
            }
        }

        return encontrado;
    }
}
