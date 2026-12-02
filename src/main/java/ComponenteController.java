import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ComponenteController {

    private final Map<String, Produto> produtos;
    private final Map<String, Kit> kits;

    public ComponenteController() {
        this.produtos = new HashMap<>();
        this.kits = new HashMap<>();
    }

    public Produto cadastrarProduto(String id, String nome, String descricao, double preco) {
        validarCamposBasicos(id, nome, descricao);
        validarIdDisponivel(id);
        validarPreco(preco);

        Produto produto = new Produto(id, nome, descricao, preco);
        produtos.put(id, produto);
        return produto;
    }

    public void atualizarPrecoProduto(String idProduto, double novoPreco) {
        validarPreco(novoPreco);
        Produto produto = buscarProdutoPorId(idProduto);
        produto.setPreco(novoPreco);
    }

    public Kit cadastrarKit(String id, String nome, String descricao) {
        validarCamposBasicos(id, nome, descricao);
        validarIdDisponivel(id);

        Kit kit = new Kit(id, nome, descricao);
        kits.put(id, kit);
        return kit;
    }

    public void adicionarAoKit(String idKit, String idComponente) {
        Kit kit = buscarKitPorId(idKit);
        Componente componente = buscarComponentePorId(idComponente);
        if (componente.contem(kit)) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo direta ou indiretamente.");
        }
        kit.addProduto(componente);
    }

    public boolean removerDoKit(String idKit, String idComponente) {
        Kit kit = buscarKitPorId(idKit);
        Componente componente = buscarComponentePorId(idComponente);
        return kit.rmvProduto(componente);
    }

    public double consultarPreco(String idComponente) {
        return buscarComponentePorId(idComponente).consultaPreco();
    }

    public List<Componente> consultarComposicao(String idKit) {
        return buscarKitPorId(idKit).consultaComposicao();
    }

    public Componente buscarComponentePorId(String id) {
        validarTextoObrigatorio(id, "id");
        Componente componente = produtos.get(id);
        if (componente == null) {
            componente = kits.get(id);
        }
        if (componente == null) {
            throw new IllegalArgumentException("Componente não encontrado com id: " + id);
        }
        return componente;
    }

    public Collection<Componente> listarComponentes() {
        List<Componente> todos = new ArrayList<>(produtos.size() + kits.size());
        todos.addAll(produtos.values());
        todos.addAll(kits.values());
        return Collections.unmodifiableList(todos);
    }

    private Produto buscarProdutoPorId(String idProduto) {
        validarTextoObrigatorio(idProduto, "id");
        Produto produto = produtos.get(idProduto);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado com id: " + idProduto);
        }
        return produto;
    }

    private Kit buscarKitPorId(String idKit) {
        validarTextoObrigatorio(idKit, "id");
        Kit kit = kits.get(idKit);
        if (kit == null) {
            throw new IllegalArgumentException("Kit não encontrado com id: " + idKit);
        }
        return kit;
    }

    private void validarCamposBasicos(String id, String nome, String descricao) {
        validarTextoObrigatorio(id, "id");
        validarTextoObrigatorio(nome, "nome");
        validarTextoObrigatorio(descricao, "descrição");
    }

    private void validarTextoObrigatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("O campo " + campo + " não pode ser nulo ou vazio.");
        }
    }

    private void validarIdDisponivel(String id) {
        if (produtos.containsKey(id) || kits.containsKey(id)) {
            throw new IllegalArgumentException("Já existe um componente cadastrado com id: " + id);
        }
    }

    private void validarPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
    }
}
