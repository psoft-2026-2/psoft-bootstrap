import java.util.List;

public class AgenteLogistica implements ProdutoObserver {
    private final List<String> regioes;

    public AgenteLogistica(List<String> regioes) { this.regioes = regioes; }

    @Override
    public void aoFicarDisponivel(Produto p) {
        for (String regiao : regioes) {
            System.out.println("[Logística] Calculando melhor opção de entrega de "
                    + p.getNome() + " para " + regiao);
        }
    }
}