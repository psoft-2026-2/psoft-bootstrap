package atv7;

public class Usuario implements ProdutoListener {

    private final int id;

    public Usuario(int id) {
        this.id = id;
    }

    @Override
    public int getId() {
        return id;
    }

    public void criarAlerta(Produto produto) {
        produto.addListener(this);
    }

    public void cancelarAlerta(Produto produto) {
        produto.removerListener(id);
    }

    @Override
    public void alertaDisponivel(ProdutoEvent prod) {
        System.out.println("[Usuario " + id + "] Produto disponível! Acesse: " + prod.getLink());
    }

    @Override
    public void alertaPromocao(ProdutoEvent prod) {
        System.out.println("[Usuario " + id + "] Produto em promoção! Acesse: " + prod.getLink()
                + " | Cupom: " + prod.getCupom());
    }
}
