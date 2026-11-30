package loja;

import java.math.BigDecimal;

public class Loja {
  private Catalogo catalogo;
  public Loja () {
    Catalogo catalogo = Catalogo.getInstance();
    this.catalogo = catalogo;
  }
  public void addProduto(String nome, String desc, BigDecimal preco) {
    catalogo.addProduto(nome, desc, preco);
  }
  public void addKit(String nome) {
    catalogo.addKit(nome);
  }
  public void addToKit(String item, String kit) {
    catalogo.addToKit(item, kit);
  }
  public void remFromKit(String item, String kit) {
    catalogo.remFromKit(item, kit);
  }
  public BigDecimal getPreco(String item) {
    return catalogo.getPreco(item);
  }
  public String getKitComposition(String kit) {
    return catalogo.getKitComposition(kit);
  }
}
