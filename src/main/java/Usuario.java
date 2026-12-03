public class Usuario implements ProdutoListener {

    private final String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    @Override
    public void produtoDisponivel(ProdutoEvent e) {
        System.out.println(
            "[Usuário: " + nome + "] "
            + e.getSource().getNome() + " está disponível!"
        );

        System.out.println("Link: " + e.getLink());
    }

    @Override
    public void produtoEmPromocao(ProdutoEvent e) {
        System.out.println(
            "[Usuário: " + nome + "] "
            + e.getSource().getNome() + " entrou em promoção!"
        );

        System.out.println("Link: " + e.getLink());
        System.out.println(
            "Código promocional: " + e.getCodigoPromocional()
        );
    }
}
