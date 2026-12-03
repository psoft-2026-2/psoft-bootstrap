public class ProdutoEvent {

    private String nome;
    private String link;
    private String cupomDesconto;

    public ProdutoEvent(String nome, String link, String cupomDesconto) {
        if (nome == null) throw new IllegalArgumentException("Nome nao pode ser nulo");
        if (link == null) throw new IllegalArgumentException("Link nao pode ser nulo");
        this.nome = nome;
        this.link = link;
        this.cupomDesconto = cupomDesconto;
    }

    public String getNome() {
        return nome;
    }

    public String getLink() {
        return link;
    }

    public String getCupomDesconto() {
        return cupomDesconto;
    }
}
