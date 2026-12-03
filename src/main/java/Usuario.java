public class Usuario implements Listener {

    private String nome;
    private String email;

    public Usuario(String nome, String email) {
        if (nome == null) throw new IllegalArgumentException("Nome nao pode ser nulo");
        if (email == null) throw new IllegalArgumentException("Email nao pode ser nulo");
        this.nome = nome;
        this.email = email;
    }

    @Override
    public void notificaPromocao(ProdutoEvent p) {
        System.out.println("Para " + nome + " <" + email + ">: " + p.getNome()
                + " em promoção: " + p.getLink() + " | Cupom: " + p.getCupomDesconto());
    }

    @Override
    public void notificaDisponivel(ProdutoEvent p) {
        System.out.println("Para " + nome + " <" + email + ">: " + p.getNome()
                + " disponível: " + p.getLink());
    }
}
