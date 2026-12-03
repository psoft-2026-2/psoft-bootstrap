package monitoramento;

import java.util.LinkedHashMap;
import java.util.Map;

public class AgenteLogistica extends AgenteAdapter {

    private static final Map<String, Double> FATOR_POR_REGIAO = new LinkedHashMap<>();

    static {
        FATOR_POR_REGIAO.put("Nordeste", 1.0);
        FATOR_POR_REGIAO.put("Norte", 1.5);
        FATOR_POR_REGIAO.put("Centro-Oeste", 1.3);
        FATOR_POR_REGIAO.put("Sudeste", 1.2);
        FATOR_POR_REGIAO.put("Sul", 1.4);
    }

    private final Map<String, Map<String, Double>> entregasCalculadas = new LinkedHashMap<>();

    @Override
    public void notificarDisponibilidade(ProdutoEvent evento) {
        calcularEntrega(evento.getProduto());
    }

    public Map<String, Double> calcularEntrega(Produto produto) {
        Map<String, Double> fretes = new LinkedHashMap<>();
        for (Map.Entry<String, Double> regiao : FATOR_POR_REGIAO.entrySet()) {
            fretes.put(regiao.getKey(), produto.getFrete() * regiao.getValue());
        }
        entregasCalculadas.put(produto.getNome(), fretes);
        System.out.println("[Logística] Fretes calculados para " + produto.getNome() + ": " + fretes);
        return fretes;
    }

    public Map<String, Double> getEntrega(String nomeProduto) {
        return entregasCalculadas.get(nomeProduto);
    }
}
