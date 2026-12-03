package atividade7;

import java.util.List;

public class AgenteLogistica implements DisponibilidadeObserver {
    private final List<String> regioes = List.of("Nordeste", "Sudeste", "Sul");

    @Override
    public void aoFicarDisponivel(Produto produto) {
        System.out.println("[Logística] " + produto.getNome()
                + " disponível. Calculando melhor opção de entrega para:");
        for (String regiao : regioes) {
            System.out.println("    - " + regiao);
        }
    }
}
