package atv7;

import java.util.Objects;

public class AgenteLogisticaAdapter implements SiteListener {
    private final AgenteEntregas entregas;
    private final AgenteRecomendador recomendador;

    public AgenteLogisticaAdapter(AgenteEntregas entregas, AgenteRecomendador recomendador) {
        this.entregas = Objects.requireNonNull(entregas, "entregas");
        this.recomendador = Objects.requireNonNull(recomendador, "recomendador");
    }

    @Override
    public void produtoDisponivel(SiteEvent event) {
        entregas.calcularEntrega();
    }

    @Override
    public void produtoEmPromocao(SiteEvent event) {
        recomendador.atualizarRecomendacoes();
    }
}
