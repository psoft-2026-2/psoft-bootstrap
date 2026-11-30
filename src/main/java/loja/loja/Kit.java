package loja;

import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

public class Kit implements Item {
  private String nome;
  private List<Item> itens;
  public Kit(String nome) {
    this.nome = nome;
    this.itens = new ArrayList<>();
  }
  public void add(Item item) {
    this.itens.add(item);
  }
  public void remove(Item item) {
    this.itens.remove(item);
  }
  @Override
  public BigDecimal getPreco() {
    BigDecimal total = BigDecimal.ZERO;
    for (Item item : itens) {
        total = total.add(item.getPreco());
    }
    return total;
  }
  @Override
  public String getItem() {
    if (itens.isEmpty()) {
      return nome;
    }
    String resultado = nome + " (";
    for (int i = 0; i < itens.size(); i++) {
      resultado += itens.get(i).getItem();
      if (i < itens.size() - 1) {
        resultado += ", ";
      }
    }
    resultado += ")";
    return resultado;
  }
}
