public class Usuario implements ProdutoListener {

    private String email;

    public Usuario(String email) {
        this.email = email;
    }

    @Override
    public void notificaDisponibilidadeProduto(ProdutoEvent p) {
        System.out.println("[" + this.email + "], o produto está disponível em " + p.getProduto().getLink());
    }

    @Override
    public void notificaProdutoPromocao(ProdutoEvent p) {
        System.out.println("[" + this.email + "], o produto está em promoção em " + p.getProduto().getLink()
                + " com o código promocional " + p.getCodigo());
    }
}
