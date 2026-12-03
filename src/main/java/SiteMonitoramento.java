import java.util.Collection;
import java.util.HashMap;
import java.util.Map;


public class SiteMonitoramento {

    private final Map<String, Produto> produtosMonitorados;
    private final AgenteLogistica agenteLogistica;
    private final AgenteRecomendacao agenteRecomendacao;

    public SiteMonitoramento(AgenteLogistica agenteLogistica, AgenteRecomendacao agenteRecomendacao) {
        if (agenteLogistica == null || agenteRecomendacao == null) {
            throw new IllegalArgumentException("Os agentes de logística e recomendação não podem ser nulos.");
        }
        this.produtosMonitorados = new HashMap<>();
        this.agenteLogistica = agenteLogistica;
        this.agenteRecomendacao = agenteRecomendacao;
    }

    public Produto registrarProduto(
            String id,
            String nome,
            String categoria,
            String link,
            double preco,
            boolean disponivel) {
        validarTextoObrigatorio(id, "id");
        validarTextoObrigatorio(nome, "nome");
        validarTextoObrigatorio(categoria, "categoria");
        validarTextoObrigatorio(link, "link");
        validarPreco(preco);
        if (produtosMonitorados.containsKey(id)) {
            throw new IllegalArgumentException("Já existe um produto monitorado com id: " + id);
        }
        Produto produto = new Produto(id, nome, categoria, link, preco, disponivel);
        produto.addListener(agenteLogistica);
        produto.addListener(agenteRecomendacao);
        produtosMonitorados.put(id, produto);
        return produto;
    }

    public void criarAlerta(Usuario usuario, String idProduto) {
        validarUsuario(usuario);
        usuario.criarAlerta(buscarProduto(idProduto));
    }

    public void removerAlerta(Usuario usuario, String idProduto) {
        validarUsuario(usuario);
        usuario.removerAlerta(buscarProduto(idProduto));
    }

    public void atualizarDisponibilidade(String idProduto, boolean disponivel) {
        buscarProduto(idProduto).setDisponivel(disponivel);
    }

    public void atualizarPreco(String idProduto, double novoPreco) {
        validarPreco(novoPreco);
        buscarProduto(idProduto).setPreco(novoPreco);
    }

    public void adicionarCupom(String idProduto, String codigoCupom) {
        validarTextoObrigatorio(codigoCupom, "código promocional");
        buscarProduto(idProduto).adicionarCupom(codigoCupom);
    }

    public Produto buscarProduto(String idProduto) {
        validarTextoObrigatorio(idProduto, "id");
        Produto produto = produtosMonitorados.get(idProduto);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado com id: " + idProduto);
        }
        return produto;
    }

    public Collection<Produto> listarProdutos() {
        return produtosMonitorados.values();
    }

    public AgenteLogistica getAgenteLogistica() {
        return agenteLogistica;
    }

    public AgenteRecomendacao getAgenteRecomendacao() {
        return agenteRecomendacao;
    }

    private void validarTextoObrigatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("O campo " + campo + " não pode ser nulo ou vazio.");
        }
    }

    private void validarPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
    }

    private void validarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("O usuário não pode ser nulo.");
        }
    }
}
