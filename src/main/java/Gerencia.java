import java.util.ArrayList;
import java.util.List;

/**
 * Classe de gerencia do catalogo da loja.
 * Possui 0..* Item (agregacao) e trabalha apenas com a interface Item
 * logo novos tipos de produtos/composicoes nao exigem alteracao aqui
 */
public class Gerencia {

    private List<Item> itens;

    public Gerencia() {
        this.itens = new ArrayList<>();
    }

    public double valorTotal() {
        double total = 0;
        for (Item item : this.itens) {
            total += item.getPreco();
        }
        return total;
    }

    public void addComposicao(Item i) {
        this.itens.add(i);
    }

    public void removerComposicao(Item i) {
        this.itens.remove(i);
    }

    public double valorProduto(Item i) {
        return i.getPreco();
    }

    public double valorKitPromocional(Item i) {
        return i.getPreco();
    }

    public void adicionarProduto(Item i) {
        this.itens.add(i);
    }

    public void removerProduto(Item i) {
        this.itens.remove(i);
    }
}
