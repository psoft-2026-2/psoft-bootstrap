package atv7;

public interface ProdutoListener {

    int getId();

    void alertaDisponivel(ProdutoEvent prod);

    void alertaPromocao(ProdutoEvent prod);
}
