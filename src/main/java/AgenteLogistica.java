public class AgenteLogistica implements ObservableDisponibilidade {

    @Override
    public void notificaDisponivel(Produto produto) {
        calculaLogistica(produto);
    }

    public void calculaLogistica(Produto produto) {
        System.out.println("Calculando a melhor opção de entrega para "
                + produto.getNome() + " (loja: " + produto.getLoja() + ")");
    }
}
