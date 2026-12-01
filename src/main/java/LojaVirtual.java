import java.util.*;

public class LojaVirtual {
    private List<ProdutoComposite> catalogo;

    public LojaVirtual() {
        this.catalogo = new ArrayList<>();
    }

    public void cadastrarProduto(String nome, String descricao, double preco) {
        catalogo.add(new Produto(nome, descricao, preco));
    }

    public boolean removerProduto(int indice) {
        if (!indiceValido(indice)) {
            return false;
        }
        catalogo.remove(indice);
        return true;
    }

    public String exibirProduto(int indice) {
        if (!indiceValido(indice)) {
            return "Produto nao encontrado";
        }
        return catalogo.get(indice).exibirProduto();
    }

    public List<ProdutoComposite> exibirProdutos() {
        return List.copyOf(catalogo);
    }

    public Kit criarKit(String nome, String descricao, List<ProdutoComposite> componentes) {
        if (componentes == null) throw new IllegalArgumentException("Componentes nao podem ser nulos");

        Kit kit = new Kit(nome, descricao);
        for (ProdutoComposite p : componentes) {
            kit.adicionarProduto(p);
        }
        catalogo.add(kit);
        return kit;
    }

    public String exibirCatalogo() {
        if (catalogo.isEmpty()) {
            return "Catalogo vazio";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < catalogo.size(); i++) {
            if (i > 0) sb.append("\n");
            sb.append("[").append(i).append("] ").append(catalogo.get(i).exibirProduto());
        }
        return sb.toString();
    }

    private boolean indiceValido(int indice) {
        return indice >= 0 && indice < catalogo.size();
    }
}
