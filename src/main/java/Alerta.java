public class Alerta implements ProdutoListener {
    private String email;

    public Alerta(String email) {
        if (email == null || email.isBlank())
            throw new IllegalArgumentException("Email nao pode ser nulo ou vazio");
        this.email = email;
    }

    @Override
    public void notificaDisponivel(ProdutoEvent e) {
        System.out.println(
                "Usuário " + email + ", o produto está disponível. Entre em: " + e.getLink() + " e compre já!");
    }

    @Override
    public void notificaPromocional(ProdutoEvent e) {
        System.out
                .println("Usuário " + email + ", o produto está disponível. Entre em: " + e.getLink() + "e compre já!"
                        + " | codigo promocional: " + e.getCodigoPromocional());
    }
}
