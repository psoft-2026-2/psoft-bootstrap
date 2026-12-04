/**
 * Agente de logistica: so se interessa quando o produto fica disponivel
 * para calcular a melhor opcao de entrega para diferentes regioes
 */
public class AgenteLogistica extends AlertaAdapter {

    @Override
    public void notificarDisponivel(ProdutoEvent e) {
        System.out.println("[Agente Logistica] Calculando melhor opcao de entrega para "
                + e.getProduto().getNome() + " (" + e.getLink() + ")");
    }
}