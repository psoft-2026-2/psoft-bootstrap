import java.util.Collections;
import java.util.List;

// Controller: é o único ponto de contato do cliente com o sistema.
public class PainelLoja {
    private List<Catalogo> catalogo;
    private CriarProduto criarProduto;
    private CriarKit criarKit;
    private MontarKit montarKit = new MontarKit();

    public PainelLoja(List<Catalogo> catalogo) {
        this.catalogo = catalogo;
        this.criarProduto = new CriarProduto(catalogo);
        this.criarKit = new CriarKit(catalogo);
    }

    public Produto criarProduto(String nome, String descricao, double preco) {
        return criarProduto.criar(nome, descricao, preco);
    }

    public Kit criarKit(String nome, String descricao) {
        return criarKit.criar(nome, descricao);
    }

    public void adicionarAoKit(Kit kit, Catalogo item) {
        montarKit.adicionar(kit, item);
    }

    public void removerDoKit(Kit kit, Catalogo item) {
        montarKit.remover(kit, item);
    }

    public double consultarPreco(Catalogo item) {
        return item.getPreco();
    }

    public List<Catalogo> consultarComposicao(Kit kit) {
        return kit.getComposicao();
    }

    public List<Catalogo> listarCatalogo() {
        return Collections.unmodifiableList(catalogo);
    }
}