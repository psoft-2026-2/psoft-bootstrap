import java.util.List;

//Observer concreto: só reage quando um produto fica disponível
public class AgenteLogistico extends Interessado {

    private List<String> regioes = List.of("Nordeste", "Sudeste", "Sul", "Norte", "Centro-Oeste");

    @Override
    public void prodDisponivel(Produto p) {
        System.out.println("[Agente Logístico] Calculando melhor opção de entrega para " + p.getNome() + ":");
        for (String regiao : regioes) {
            System.out.println("   - " + regiao + ": " + melhorEntrega(regiao));
        }
    }

    private String melhorEntrega(String regiao) {
        return switch (regiao) {
            case "Nordeste", "Sudeste" -> "Expressa";
            case "Sul" -> "Convencional";
            default -> "Econômica";
        };
    }
}
