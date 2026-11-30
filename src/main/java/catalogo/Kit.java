package catalogo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kit implements ItemVenda {

    private final String nome;
    private final String descricao;
    private final List<ItemVenda> itens = new ArrayList<>();

    public Kit(String nome, String descricao) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do kit não pode ser vazio.");
        }
        this.nome = nome;
        this.descricao = descricao == null ? "" : descricao;
    }

    public void adicionar(ItemVenda item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo.");
        }
        if (item == this || (item instanceof Kit kit && kit.contem(this))) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo.");
        }
        itens.add(item);
    }

    public boolean remover(ItemVenda item) {
        return itens.remove(item);
    }

    public List<ItemVenda> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public boolean contem(ItemVenda item) {
        for (ItemVenda i : itens) {
            if (i == item || (i instanceof Kit kit && kit.contem(item))) {
                return true;
            }
        }
        return false;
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
        double precoTotal = 0.0;
        for (ItemVenda item : itens) {
            precoTotal += item.getPreco();
        }
        return precoTotal;
    }

    @Override
    public String exibir(int nivel) {
        StringBuilder sb = new StringBuilder();
        sb.append("  ".repeat(nivel)).append("+ ").append(nome)
          .append(" (").append(descricao).append(") ")
          .append(String.format("R$ %.2f", getPreco()));
        for (ItemVenda item : itens) {
            sb.append(System.lineSeparator()).append(item.exibir(nivel + 1));
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return exibir(0);
    }
}
