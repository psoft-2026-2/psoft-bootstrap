package atv7;

/**
 * Só se interessa por disponibilidade: estende o adapter e sobrescreve apenas esse evento.
 */
public class AgenteLogistica extends ProdutoAdapter {

    @Override
    public void produtoDisponivel(ProdutoEvent s) {
        System.out.println("[Logística] Calculando a melhor opção de entrega de " + s.getNome()
                + " para as diferentes regiões.");
    }
}
