import java.util.ArrayList;
import java.util.Objects;
import java.util.List;

public class AgenteLogistica extends ProdutoListenerAdapter {
    private List<String> regioes;
    
    public AgenteLogistica(List<String> regioes) {
        Objects.requireNonNull(regioes, "As regiões de entrega não foram informadas");
        this.regioes = new ArrayList<>(regioes);
    }

    @Override
    public void produtoDisponivel(ProdutoEvent p) {
        for (String regiao : regioes) {
            System.out.println("[Logística] Calculando melhor rota para produto " + p.getProduto().getNome()
                + " disponível em " + p.getProduto().getLinkAcesso() + " para região " + regiao);
        }
    }
}
