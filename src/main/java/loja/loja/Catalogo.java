package loja;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Catalogo {
  private static Catalogo instance = null;
  private List<Item> itens;
  private Catalogo() {
    this.itens = new ArrayList<>();
  }
  public static Catalogo getInstance() {
    if (instance == null) {
      this.instance = new Catalogo();
    }
    return instance;
  }
  // complexidade aumentou devido a um erro na modelagem, seria possivel fazer de forma mais simples
  public void addProduto(String nome, String desc, BigDecimal preco) {
    if (nome == null) {
      return;
    }
    for (Item i : itens) {
      String itemNome = i.getItem();
      if (i instanceof Kit) {
        int idx = itemNome.indexOf(" (");
        if (idx != -1) {
          itemNome = itemNome.substring(0, idx);
        }
      }
      if (itemNome.equals(nome)) {
        return;
      }
    }
    itens.add(new Produto(nome, desc, preco));
  }
  public void addKit(String nome) {
    if (nome == null) {
      return;
    }
    for (Item i : itens) {
      String itemNome = i.getItem();
      if (i instanceof Kit) {
        int idx = itemNome.indexOf(" (");
        if (idx != -1) {
          itemNome = itemNome.substring(0, idx);
        }
      }
      if (itemNome.equals(nome)) {
        return;
      }
    }
    itens.add(new Kit(nome));
  }
  public void addToKit(String item, String kit) {
    if (item == null || kit == null || item.equals(kit)) {
      return;
    }
    Item foundItem = null;
    Kit foundKit = null;
    for (Item i : itens) {
      String itemNome = i.getItem();
      if (i instanceof Kit) {
        int idx = itemNome.indexOf(" (");
        if (idx != -1) {
          itemNome = itemNome.substring(0, idx);
        }
      }
      if (itemNome.equals(item)) {
        foundItem = i;
      }
      if (i instanceof Kit && itemNome.equals(kit)) {
        foundKit = (Kit) i;
      }
    }
    if (foundItem != null && foundKit != null) {
      foundKit.add(foundItem);
    }
  }
  public void remFromKit(String item, String kit) {
    if (item == null || kit == null) {
      return;
    }
    Item foundItem = null;
    Kit foundKit = null;
    for (Item i : itens) {
      String itemNome = i.getItem();
      if (i instanceof Kit) {
        int idx = itemNome.indexOf(" (");
        if (idx != -1) {
          itemNome = itemNome.substring(0, idx);
        }
      }
      if (itemNome.equals(item)) {
        foundItem = i;
      }
      if (i instanceof Kit && itemNome.equals(kit)) {
        foundKit = (Kit) i;
      }
    }
    if (foundItem != null && foundKit != null) {
      foundKit.remove(foundItem);
    }
  }
  public BigDecimal getPreco(String item) {
    if (item == null) {
      return BigDecimal.ZERO;
    }
    for (Item i : itens) {
      String itemNome = i.getItem();
      if (i instanceof Kit) {
        int idx = itemNome.indexOf(" (");
        if (idx != -1) {
          itemNome = itemNome.substring(0, idx);
        }
      }
      if (itemNome.equals(item)) {
        return i.getPreco();
      }
    }
    return BigDecimal.ZERO;
  }
  public String getKitComposition(String kit) {
    if (kit == null) {
      return "";
    }
    for (Item i : itens) {
      if (i instanceof Kit) {
        String itemNome = i.getItem();
        int idx = itemNome.indexOf(" (");
        if (idx != -1) {
          itemNome = itemNome.substring(0, idx);
        }
        if (itemNome.equals(kit)) {
          return i.getItem();
        }
      }
    }
    return "";
  }
}
