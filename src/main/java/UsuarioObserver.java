public class UsuarioObserver implements ProdutoListener {
    private String email;

    public UsuarioObserver(String email) {
        if (email == null || email.isBlank()) throw new IllegalArgumentException("Email nao pode ser nulo ou em branco");
        this.email = email;
    }

    @Override
    public void notificaDisponivel(ProdutoEvent e) {
        System.out.println("[Usuario " + email + "] Produto disponivel! Acesse: " + e.getLink());
    }

    @Override
    public void notificaPromocional(ProdutoEvent e) {
        System.out.println("[Usuario " + email + "] Produto em promocao! Acesse: " + e.getLink()
                + " | codigo promocional: " + e.getCodigoPromocional());
    }
}
