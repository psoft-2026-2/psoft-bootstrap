import java.util.*;

public class AgenteLogistica extends AgentAdapter {
    private List<String> regioes;

    public AgenteLogistica(List<String> regioes) {
        if (regioes == null) throw new IllegalArgumentException("Regioes nao pode ser nulo");
        this.regioes = new ArrayList<>(regioes);
    }

    @Override
    public void notificaDisponivel(ProdutoEvent e) {
        for (String regiao : regioes) {
            System.out.println("[Logistica] Calculando a melhor opcao de entrega do produto "
                    + e.getLink() + " para a regiao " + regiao);
        }
    }
}
