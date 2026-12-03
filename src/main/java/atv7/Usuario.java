package atv7;

public class Usuario implements Componente {

    private int id;

    public Usuario(int id) {
        this.id = id;
    }

    @Override
    public int getId() {
        return id;
    }

    public void criarAlerta(Produto produto) {
        produto.add(this);
    }

    public void removerAlerta(Produto produto) {
        produto.remover(id);
    }

    @Override
    public String produtoDisponivel(ProdutoEvent p) {
        return "[Usuário #" + id + "] O produto que você acompanha está disponível! Acesse: "
                + p.getLink();
    }

    @Override
    public String promocaoProduto(ProdutoEvent p) {
        return "[Usuário #" + id + "] O produto que você acompanha entrou em promoção! Acesse: "
                + p.getLink() + " | Código promocional: " + p.getCodigo();
    }
}