import java.util.ArrayList;
import java.util.List;

public class Loja {

    private List<Produto> catalogo;

    public Loja() {
        this.catalogo = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        catalogo.add(produto);
    }

    public Produto adicionarProduto(String tipo, int id, String nome, String descricao, double preco) {
        Produto produto;
        switch (tipo.toLowerCase()) {
            case "livro":
                produto = criarLivro(id, nome, descricao, preco);
                break;
            case "computador":
                produto = criarComputador(id, nome, descricao, preco);
                break;
            case "acessorio":
                produto = criarAcessorio(id, nome, descricao, preco);
                break;
            case "kit":
                produto = criarKit(id, nome, descricao);
                break;
            default:
                throw new IllegalArgumentException("Tipo de produto desconhecido: " + tipo);
        }
        catalogo.add(produto);
        return produto;
    }

    public Livro criarLivro(int id, String nome, String descricao, double preco) {
        return new Livro(id, nome, descricao, preco);
    }

    public Computador criarComputador(int id, String nome, String descricao, double preco) {
        return new Computador(id, nome, descricao, preco);
    }

    public Acessorio criarAcessorio(int id, String nome, String descricao, double preco) {
        return new Acessorio(id, nome, descricao, preco);
    }

    public Kit criarKit(int id, String nome, String descricao) {
        return new Kit(id, nome, descricao);
    }

    public void removerProduto(Produto produto) {
        catalogo.remove(produto);
    }

    public List<Produto> getCatalogo() {
        return catalogo;
    }

    public void adicionarProdutoKit(Kit kit, Produto produto) {
        kit.adicionarProduto(produto);
    }

    public void removerProdutoKit(Kit kit, Produto produto) {
        kit.removerProduto(produto);
    }

    public String detalharProdutoKit(Kit kit, int id) {
        return kit.detalharProduto(id);
    }

    @Override
    public String toString() {
        StringBuilder resultado = new StringBuilder();
        resultado.append("Loja{catalogo=[");
        for (int i = 0; i < catalogo.size(); i++) {
            resultado.append(catalogo.get(i).toString());
            if (i < catalogo.size() - 1) {
                resultado.append(", ");
            }
        }
        resultado.append("]}");
        return resultado.toString();
    }
}
