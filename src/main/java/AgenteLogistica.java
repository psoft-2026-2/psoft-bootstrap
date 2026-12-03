import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteLogistica implements ObservadorDisponibilidade {
    private List<String> regioes;
    private Map<String, Map<String, String>> opcoesEntregaPorProduto;

    public AgenteLogistica(List<String> regioes) {
        this.regioes = regioes;
        this.opcoesEntregaPorProduto = new HashMap<>();
    }

    @Override
    public void notificarDisponibilidade(Produto produto) {
        Map<String, String> melhoresOpcoes = calcularMelhorEntrega(produto);
        opcoesEntregaPorProduto.put(produto.getNome(), melhoresOpcoes);
        System.out.println("[Agente de Logística] Opções de entrega atualizadas para '"
                + produto.getNome() + "': " + melhoresOpcoes);
    }

    public Map<String, String> calcularMelhorEntrega(Produto produto) {
        Map<String, String> opcoes = new HashMap<>();
        for (String regiao : regioes) {
            opcoes.put(regiao, "Transportadora Express - Melhor frete calculado para " + regiao);
        }
        return opcoes;
    }

    public Map<String, String> getOpcoesEntrega(String nomeProduto) {
        return opcoesEntregaPorProduto.getOrDefault(nomeProduto, Collections.emptyMap());
    }
}