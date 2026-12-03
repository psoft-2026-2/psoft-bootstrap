public class Cliente implements Observador {
    private final String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }

    @Override
    public void produtoDispo(Produto p) {
        System.out.println("[Cliente " + nome + "] " + p.getNome()
                + " está disponível! Acesse: " + p.getLink());
    }

    @Override
    public void produtoPromo(Produto p) {
        System.out.println("[Cliente " + nome + "] " + p.getNome()
                + " entrou em promoção por R$ " + String.format("%.2f", p.getPreco())
                + "! Acesse: " + p.getLink()
                + " | Código promocional: " + p.getCodigoPromocional());
    }

    public String getNome() { return nome; }
}