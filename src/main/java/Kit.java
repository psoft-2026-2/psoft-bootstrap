import java.util.ArrayList;
import java.util.List;

public class Kit extends Produto {

    private final List<Produto> itens = new ArrayList<>();

    public Kit(int id, String nome, String descricao) {
        super(id, nome, descricao);
    }

    public void addProduto(Produto produto) {
        itens.add(produto);
    }

    public boolean removeProduto(int idProduto) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getId() == idProduto) {
                itens.remove(i);
                return true;
            }
        }
        return false;
    }

    public Produto buscarProduto(int idProduto) {
        for (Produto produto : itens) {
            if (produto.getId() == idProduto) {
                return produto;
            }
        }
        return null;
    }

    public List<Produto> getProdutos() {
        return new ArrayList<>(itens);
    }

    @Override
    public double calcularPreco() {
        double total = 0;
        for (Produto produto : itens) {
            total += produto.calcularPreco();
        }
        return total;
    }

    public void listarComposicao() {
        System.out.println(getNome() + " - R$ " + calcularPreco());
        for (Produto produto : itens) {
            if (produto instanceof Kit) {
                ((Kit) produto).listarComposicao();
            } else {
                System.out.println("  " + produto.getNome() + " - R$ " + produto.calcularPreco());
            }
        }
    }
}
