package atv6;

/**
 * Componente do padrão Composite.
 * Tanto um Produto individual quanto um Kit são itens do catálogo,
 * e o cliente consulta informações e preço da mesma forma para ambos.
 */
public interface ItemCatalogo {

    int getId();

    String getNome();

    String getDescricao();

    double getPreco();
}
