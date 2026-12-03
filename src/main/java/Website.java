import java.util.ArrayList;
import java.util.List;

public class Website {

    private List<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void listarProdutos() {
        System.out.println("\n=== PRODUTOS DO SITE ===");

        for (Produto produto : produtos) {
            System.out.println("Nome: " + produto.getNome());
            System.out.println("Preco: R$ " + produto.getPreco());
            System.out.println("Disponivel: "
                    + produto.isDisponivel());
            System.out.println("---------------------");
        }
    }
}