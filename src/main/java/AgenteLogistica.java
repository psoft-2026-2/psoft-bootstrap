public class AgenteLogistica extends ObservadorAdapter {

    @Override
    public void produtoDispo(Produto p) {
        System.out.println("[Logística] " + p.getNome()
                + " disponível: recalculando melhor opção de entrega por região (frete base R$ "
                + String.format("%.2f", p.getFrete()) + ")");
    }
}