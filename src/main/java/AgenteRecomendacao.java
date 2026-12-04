public class AgenteRecomendacao implements ObserverPromo {
    
    @Override
    public void onPromocao(Produto p) {
        System.out.println("[Recomendação] Atualização com recomendações para a promoção " + p.getName());
    }
}
