package atv6;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/** Gerencia os itens do catálogo (produtos e kits). */
public class CatalogoDeProdutos {

    private final Map<Integer, ItemCatalogo> itens = new LinkedHashMap<>();
    private int proximoId = 1;

    public Produto criarProduto(String nome, String descricao, double preco) {
        Produto produto = new Produto(proximoId++, nome, descricao, preco);
        itens.put(produto.getId(), produto);
        return produto;
    }

    public Kit criarKit(String nome, String descricao) {
        Kit kit = new Kit(proximoId++, nome, descricao);
        itens.put(kit.getId(), kit);
        return kit;
    }

    public ItemCatalogo buscarItem(int id) {
        ItemCatalogo item = itens.get(id);
        if (item == null) {
            throw new NoSuchElementException("Item " + id + " não encontrado");
        }
        return item;
    }

    /** Exclui o item do catálogo e o remove de todos os kits que o contêm. */
    public void excluirItem(int id) {
        ItemCatalogo item = buscarItem(id);
        itens.remove(id);
        for (ItemCatalogo outro : itens.values()) {
            if (outro instanceof Kit kit) {
                while (kit.removerItem(item)) { }
            }
        }
    }

    public void editarPreco(int idProduto, double novoPreco) {
        ItemCatalogo item = buscarItem(idProduto);
        if (!(item instanceof Produto produto)) {
            throw new IllegalArgumentException("O preço de um kit é calculado a partir dos seus itens");
        }
        produto.setPreco(novoPreco);
    }

    /** Funciona igual para produto ou kit, graças ao Composite. */
    public double consultarPreco(int id) {
        return buscarItem(id).getPreco();
    }

    public void adicionarAoKit(int idKit, int idItem) {
        getKit(idKit).adicionarItem(buscarItem(idItem));
    }

    public void removerDoKit(int idKit, int idItem) {
        getKit(idKit).removerItem(idItem);
    }

    public List<ItemCatalogo> consultarComposicao(int idKit) {
        return getKit(idKit).consultarComposicao();
    }

    public List<ItemCatalogo> listarItens() {
        return new ArrayList<>(itens.values());
    }

    private Kit getKit(int id) {
        if (!(buscarItem(id) instanceof Kit kit)) {
            throw new IllegalArgumentException("Item " + id + " não é um kit");
        }
        return kit;
    }
}
