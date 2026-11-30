package loja;

import java.math.BigDecimal;

public class Produto implements Item {
  private String nome;
  private String desc;
  private BigDecimal preco;
  public Produto(String nome, String desc, BigDecimal preco) {
    this.nome = nome;
    this.desc = desc;
    this.preco = preco;
  }
  @Override
  public BigDecimal getPreco() {
    return preco;
  }
  @Override
  public String getItem() {
    return nome;
  }
}
