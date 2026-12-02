package atv6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Composto do Composite: um kit agrupa itens do catálogo,
 * que podem ser produtos individuais ou outros kits.
 */
public class Kit implements ItemCatalogo {

    private final int id;
    private String nome;
    private String descricao;
    private final List<ItemCatalogo> itens = new ArrayList<>();

    public Kit(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }

    @Override
    public int getId() { return id; }

    @Override
    public String getNome() { return nome; }

    public void setNome(String nome) { this.nome = nome; }

    @Override
    public String getDescricao() { return descricao; }

    public void setDescricao(String descricao) { this.descricao = descricao; }

    /** Preço total = soma dos preços de todos os itens (recursivo para sub-kits). */
    @Override
    public double getPreco() {
        double total = 0;
        for (ItemCatalogo item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    public void adicionarItem(ItemCatalogo item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo");
        }
        if (item == this || (item instanceof Kit k && k.contem(this))) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo");
        }
        itens.add(item);
    }

    public boolean removerItem(ItemCatalogo item) {
        return itens.remove(item);
    }

    public boolean removerItem(int idItem) {
        return itens.removeIf(i -> i.getId() == idItem);
    }

    /** Itens diretos do kit (somente leitura). */
    public List<ItemCatalogo> consultarComposicao() {
        return Collections.unmodifiableList(itens);
    }

    /** Verifica se o item está neste kit, em qualquer nível. */
    public boolean contem(ItemCatalogo alvo) {
        for (ItemCatalogo item : itens) {
            if (item == alvo || (item instanceof Kit k && k.contem(alvo))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("[Kit] %s (R$ %.2f)", nome, getPreco());
    }
}
