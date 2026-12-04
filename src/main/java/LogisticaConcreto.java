import java.util.HashMap;
import java.util.Map;

public class LogisticaConcreto extends ProdutoListenerAdapter {
    private final Map<String, Map<String, Integer>> opcoes = new HashMap<>();
    private final Map<Produto, Map<String, String>> melhoresEntregas = new HashMap<>();

    public void adicionarOpcao(String regiao, String transportadora, int frete) {
        if (regiao == null || regiao.isBlank() || transportadora == null || transportadora.isBlank()) {
            throw new IllegalArgumentException("Região e transportadora obrigatórias.");
        }
        if (frete < 0) throw new IllegalArgumentException("Frete não pode ser negativo.");
        opcoes.computeIfAbsent(regiao, chave -> new HashMap<>()).put(transportadora, frete);
    }

    public Map<String, String> getMelhoresEntregas(Produto produto) {
        return Map.copyOf(melhoresEntregas.getOrDefault(produto, Map.of()));
    }

    @Override
    public void alertaDisponivel(AlertaEvent evento) {
        Map<String, String> melhores = new HashMap<>();
        for (String regiao : opcoes.keySet()) {
            String melhor = "Loja";
            int menorFrete = evento.getProduto().getFrete();
            for (Map.Entry<String, Integer> opcao : opcoes.get(regiao).entrySet()) {
                if (opcao.getValue() < menorFrete) {
                    menorFrete = opcao.getValue();
                    melhor = opcao.getKey();
                }
            }
            melhores.put(regiao, melhor);
        }
        melhoresEntregas.put(evento.getProduto(), melhores);
    }
}
