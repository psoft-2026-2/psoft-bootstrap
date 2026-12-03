import java.util.LinkedHashMap;
import java.util.Map;

public class AgenteLogistica implements DisponibilidadeObserver {

    private final Map<String, Double> taxaPorRegiao;
    private final Map<String, Double> melhoresOpcoes = new LinkedHashMap<>();

    public AgenteLogistica(Map<String, Double> taxaPorRegiao) {
        this.taxaPorRegiao = taxaPorRegiao;
    }

    @Override
    public void aoFicarDisponivel(Produto produto) {
        melhoresOpcoes.clear();
        for (Map.Entry<String, Double> regiao : taxaPorRegiao.entrySet()) {
            double frete = produto.getFrete() + regiao.getValue();
            melhoresOpcoes.put(regiao.getKey(), frete);
            System.out.println("[Logística] " + produto.getNome()
                + " -> " + regiao.getKey() + ": frete R$ " + String.format("%.2f", frete));
        }
    }

    public Map<String, Double> getMelhoresOpcoes() { return melhoresOpcoes; }
}