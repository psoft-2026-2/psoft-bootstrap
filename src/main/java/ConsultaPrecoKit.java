import java.util.List;

public class ConsultaPrecoKit implements Consulta {

    private Kit kit;

    public ConsultaPrecoKit(Kit kit) {
        this.kit = kit;
    }

    @Override
    public double preco() {
        return kit.valorTotal();
    }

    @Override
    public List<Produto> composicao() {
        return kit.consultaComposicao();
    }
}
