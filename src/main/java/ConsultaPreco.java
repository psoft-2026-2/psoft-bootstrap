import java.util.List;

// Consulta única: funciona para produto ou kit, pois só depende de ItemCatalogo
public class ConsultaPreco implements Consulta {

    private ItemCatalogo item;

    public ConsultaPreco(ItemCatalogo item) {
        this.item = item;
    }

    @Override
    public double preco() {
        return item.getPreco();
    }

    @Override
    public List<Produto> composicao() {
        return item.consultaComposicao();
    }
}
