package main.java;

/**
 * Componente comum do padrão Composite.
 * Produtos individuais e kits podem ser tratados pela mesma interface.
 */
public interface Produto {
    String getNome();
    String getDescricao();
    double calcularPreco();
    void consultar();
}
