package catalogo;

import java.util.ArrayList;
import java.util.List;

public class Kit implements Item {

    private String nome;
    private String descricao;
    private List<Item> componentes = new ArrayList<>();

    public Kit(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public double getPreco() {
        double total = 0;
        for (Item item : componentes) {
            total += item.getPreco();
        }
        return total;
    }

    public void adicionar(Item item) {
        componentes.add(item);
    }

    public void remover(Item item) {
        componentes.remove(item);
    }

    public List<Item> getComponentes() {
        return componentes;
    }

    @Override
    public void exibir(int nivel) {
        System.out.println("  ".repeat(nivel) + "[Kit] " + nome + " - R$ " + getPreco());
        for (Item item : componentes) {
            item.exibir(nivel + 1);
        }
    }
}