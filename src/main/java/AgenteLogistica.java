import java.util.*;

public class AgenteLogistica extends ProdutoListenerAdapter {
    private List<String> regioes;

    public AgenteLogistica(List<String> regioes) {
        if (regioes == null || regioes.isEmpty())
            throw new IllegalArgumentException("Regioes nao pode ser nulo ou vazia");
        this.regioes = new ArrayList<>(regioes);
    }

    @Override
    public void notificaDisponivel(ProdutoEvent e) {
        for (String regiao : regioes) {
            System.out.println("Calculando a melhor opção de entrega do produto "
                    + e.getLink() + " para a região " + regiao);
        }
    }
}
