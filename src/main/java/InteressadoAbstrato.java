public class InteressadoAbstrato implements Interessado{

    public InteressadoAbstrato() {
    }

    @Override
    public void recebeNotfPromocao(ProdutoPromocaoEvent evento) {}

    @Override
    public void recebeNotfDisponibilidade(ProdutoDisponivelEvent evento) {}
}
