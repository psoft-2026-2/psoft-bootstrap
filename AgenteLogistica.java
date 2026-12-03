import java.util.*;

public class AgenteLogistica implements ProdutoObserver {
    private final List<String> regioes;

    public AgenteLogistica(List<String> regioes) { this.regioes = regioes; }

    @Override
    public void atualizar(Produto p, TipoEvento evento) {
        for (String regiao : regioes) {
            System.out.println("[Logística] Calculando melhor entrega de "
                + p.getNome() + " para " + regiao);
        }
    }
}