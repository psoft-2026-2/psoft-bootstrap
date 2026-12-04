public class Alerta implements ProdutoListener {
    private String email;

    public Alerta(String email) {
        this.email = email;
    }

    @Override
    public void produtoDisponivel(ProdutoEvent p) {
        System.out.println("[" + this.email + "], o produto " + p.getProduto().getNome()
            + " está disponível em " + p.getProduto().getLinkAcesso());
    }

    @Override
    public void produtoEmPromocao(ProdutoEvent p) {
        System.out.println("[" + this.email + "], o produto " + p.getProduto().getNome()
            + " está em promoção em " + p.getProduto().getLinkAcesso() + " com o cupom " + p.getCupomPromocao());
    }
}
