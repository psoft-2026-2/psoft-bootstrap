public class Usuario implements ProdutoListener {
    @Override
    public void produtoDisponivel(ProdutoEvent e) {
        System.out.println("Produto disponível: " + e.getLink());
    }

    @Override
    public void produtoEmPromocao(ProdutoEvent e) {
        System.out.println("Produto em promoção: " + e.getLink()
                + " Código promocional: " + e.getCodigoPromocional());
    }
}
