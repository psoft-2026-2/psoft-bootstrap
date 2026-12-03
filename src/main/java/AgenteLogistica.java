public class AgenteLogistica extends InteressadoAbstrato{
    public AgenteLogistica() {
    }

    @Override
    public void recebeNotfDisponibilidade(ProdutoDisponivelEvent evento) {
        System.out.println("Produto disponível: " + evento.getLink()
                + ". Calculando a melhor opção de entrega para cada região.");
    }
}
