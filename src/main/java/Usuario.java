public class Usuario implements ObservadorDisponibilidade, ObservadorPromocao {

    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    public void seguirProduto(Produto p) {
        p.adicionarDisponibilidade(this);
        p.adicionarPromocao(this);
    }

    @Override
    public void aoFicarDisponivel(Produto p) {
        System.out.println("[Usuario " + nome + "] O Produto \"" + p.getNome()
                + "\" esta disponivel. Acesse: " + p.getLink());
    }

    @Override
    public void aoEntrarEmPromocao(Produto p) {
        System.out.println("[Usuario " + nome + "] O Produto \"" + p.getNome()
                + "\" entrou em promocao! Acesse: " + p.getLink()
                + " | Codigo promocional: " + p.getCodigoPromocional());
    }
}
