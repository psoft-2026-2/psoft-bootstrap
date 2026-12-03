package monitoramento;

public interface ProdutoListener {

    void notificarDisponibilidade(ProdutoEvent evento);

    void notificarPromocao(ProdutoEvent evento);
}
