import java.util.HashMap;
import java.util.Map;

public class AgenteLogistica extends ProductAdapter {

    private Map<String, Map<String, Double>> opcoesEntrega;

    public AgenteLogistica() {
        this.opcoesEntrega = new HashMap<>();
    }

    public void addOpcaoEntrega(String regiao,
                                String transportadora,
                                double valor) {

        opcoesEntrega
                .computeIfAbsent(regiao, r -> new HashMap<>())
                .put(transportadora, valor);
    }

    @Override
    public void disponivel(ProductEvent p) {
        System.out.println("Agente de Logística");
        System.out.println("Produto: " + p.getLink());

        for (String regiao : opcoesEntrega.keySet()) {

            Map<String, Double> opcoes = opcoesEntrega.get(regiao);

            String melhorTransportadora = null;
            double menorValor = Double.POSITIVE_INFINITY;

            for (String transportadora : opcoes.keySet()) {

                double valor = opcoes.get(transportadora);

                if (valor < menorValor) {
                    menorValor = valor;
                    melhorTransportadora = transportadora;
                }
            }

            System.out.println("Região: " + regiao);
            System.out.println("Melhor entrega: "
                    + melhorTransportadora);
            System.out.println("Valor: R$ " + menorValor);
        }

        System.out.println();
    }
}
