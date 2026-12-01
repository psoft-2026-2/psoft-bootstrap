import java.util.ArrayList;
import java.util.List;

public class Loja {

    private List<Produto> catalogo;

    public Loja() {
        this.catalogo = new ArrayList<>();
    }

    public void cadastrarProduto(Produto produto) {
        if (produto == null) throw new IllegalArgumentException("Produto não pode ser nulo");

        catalogo.add(produto);
    }

    public void cadastrarLivro(String nome, String descricao, double preco) {
        cadastrarProduto(new Livro(nome, descricao, preco));
    }

    public void cadastrarComputador(String nome, String descricao, double preco) {
        cadastrarProduto(new Computador(nome, descricao, preco));
    }

    public void cadastrarAcessorio(String nome, String descricao, double preco) {
        cadastrarProduto(new Acessorio(nome, descricao, preco));
    }

    public Kit criarKit(String nome, String descricao) {
        Kit kit = new Kit(nome, descricao);
        catalogo.add(kit);
        return kit;
    }

    public void adicionarAoKit(int indiceKit, int indiceProduto) {
        buscarKit(indiceKit).adicionar(buscarProduto(indiceProduto));
    }

    public boolean removerDoKit(int indiceKit, int indiceProduto) {
        return buscarKit(indiceKit).remover(buscarProduto(indiceProduto));
    }

    public boolean removerProduto(int indice) {
        if (!indiceValido(indice)) {
            return false;
        }
        Produto removido = catalogo.remove(indice);
        for (Produto produto : catalogo) {
            if (produto instanceof Kit kit) {
                kit.remover(removido);
            }
        }
        return true;
    }

    public String consultarNome(int indice) {
        return buscarProduto(indice).getNome();
    }

    public String consultarDescricao(int indice) {
        return buscarProduto(indice).getDescricao();
    }

    public double consultarPreco(int indice) {
        return buscarProduto(indice).getPreco();
    }

    public List<Produto> consultarComposicao(int indiceKit) {
        return List.copyOf(buscarKit(indiceKit).getItens());
    }

    public String exibirProduto(int indice) {
        return buscarProduto(indice).descrever();
    }

    public List<Produto> listarProdutos() {
        return List.copyOf(catalogo);
    }

    public String exibirCatalogo() {
        if (catalogo.isEmpty()) {
            return "Catálogo vazio";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < catalogo.size(); i++) {
            sb.append("[").append(i).append("] ").append(catalogo.get(i).descrever());
        }
        return sb.toString();
    }

    private Produto buscarProduto(int indice) {
        if (!indiceValido(indice)) throw new IllegalArgumentException("Produto não encontrado no índice " + indice);

        return catalogo.get(indice);
    }

    private Kit buscarKit(int indice) {
        if (!(buscarProduto(indice) instanceof Kit kit)) throw new IllegalArgumentException("O produto no índice " + indice + " não é um kit");

        return kit;
    }

    private boolean indiceValido(int indice) {
        return indice >= 0 && indice < catalogo.size();
    }
}
