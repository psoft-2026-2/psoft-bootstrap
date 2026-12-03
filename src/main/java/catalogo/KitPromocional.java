
package catalogo;

import java.util.ArrayList;
import java.util.List;

public class KitPromocional extends ProdutoCatalogo {

    private List<ProdutoCatalogo> produtos;

    public KitPromocional(String nome, String descricao) {
        super(nome, descricao);
        this.produtos = new ArrayList<>();
    }

    public void adicionarProduto(ProdutoCatalogo produto) {
        produtos.add(produto);
    }

    public boolean removerProduto(ProdutoCatalogo produto) {
        return produtos.remove(produto);
    }

    public List<ProdutoCatalogo> consultarComposicao() {
        return new ArrayList<>(produtos);
    }

    @Override
    public double calcularPreco() {
        double precoTotal = 0;

        for (ProdutoCatalogo produto : produtos) {
            precoTotal += produto.calcularPreco();
        }

        return precoTotal;
    }
}
