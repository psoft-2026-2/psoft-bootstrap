//Observer concreto: reage aos dois eventos
public class Usuario implements ProdutoListener {

    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    @Override
    public void prodEmPromocao(Produto p) {
        notificaUserPromo(p, p.getLink(), p.getCodigoPromocional());
    }

    @Override
    public void prodDisponivel(Produto p) {
        notificaUserDisponibilidade(p, p.getLink());
    }

    private void notificaUserPromo(Produto p, String link, int codigo) {
        System.out.println("[" + nome + "] " + p.getNome() + " entrou em promoção! Acesse: " + link
                + " | Código promocional: " + codigo);
    }

    private void notificaUserDisponibilidade(Produto p, String link) {
        System.out.println("[" + nome + "] " + p.getNome() + " está disponível! Acesse: " + link);
    }

    public String getNome() {
        return nome;
    }
}
