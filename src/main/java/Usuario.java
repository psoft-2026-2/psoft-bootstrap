public class Usuario implements Inscrito {
    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    @Override
    public void notificaDisponibilidade(Evento e) {
        Produto p = e.getProduto();
        System.out.println(nome + ": " + p.getNome() + " disponivel em " + p.getLink());
    }

    @Override
    public void notificaDesconto(Evento e) {
        Produto p = e.getProduto();
        System.out.println(nome + ": " + p.getNome() + " em promocao em " + p.getLink()
                + ", cupom " + p.getCupom().getCodigo() + ", valor do desconto " + p.getCupom().getValor());
    }
}
