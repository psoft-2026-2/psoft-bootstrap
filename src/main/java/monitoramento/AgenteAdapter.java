package monitoramento;

// Implementação vazia para que cada agente sobrescreva só o evento que lhe interessa.
public abstract class AgenteAdapter implements ProdutoListener {

    @Override
    public void notificarDisponibilidade(ProdutoEvent evento) {
    }

    @Override
    public void notificarPromocao(ProdutoEvent evento) {
    }
}
