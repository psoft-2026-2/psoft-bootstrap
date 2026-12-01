import java.util.ArrayList;
import java.util.List;

public class SistemaLoja {

    private final String nome;
    private final List<Produto> produtos = new ArrayList<>();

    public SistemaLoja(String nome) {
        this.nome = nome;
    }

    public ProdutoIndividual cadastrarIndividual(int id, String nome, String descricao, double preco) {
        ProdutoIndividual produto = new ProdutoIndividual(id, nome, descricao, preco);
        produtos.add(produto);
        return produto;
    }

    public Kit cadastrarKit(int id, String nome, String descricao) {
        Kit kit = new Kit(id, nome, descricao);
        produtos.add(kit);
        return kit;
    }

    public Produto buscar(int id) {
        for (Produto produto : produtos) {
            if (produto.getId() == id) {
                return produto;
            }
        }
        return null;
    }

    public double consultarPreco(int id) {
        Produto produto = buscar(id);
        if (produto == null) {
            return 0;
        }
        return produto.calcularPreco();
    }

    public boolean removerDoCatalogo(int id) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getId() == id) {
                produtos.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Produto> getProdutos() {
        return new ArrayList<>(produtos);
    }

    public void listarCatalogo() {
        System.out.println(nome);
        for (Produto produto : produtos) {
            System.out.println(produto.getId() + " - " + produto.getNome() + " - R$ " + produto.calcularPreco());
        }
    }
}
