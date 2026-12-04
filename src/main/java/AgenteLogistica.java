public class AgenteLogistica implements ObserverDisp {
    
    @Override
    public void onDisponivel(Produto p) {
        System.out.println("[Logística] Procurando por melhores opções de frete para " + p.getName());
    }
}
