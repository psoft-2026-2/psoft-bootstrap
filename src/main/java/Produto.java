public class Produto {
    private String nome;
    private float valor;
    private String link;
    private Cupom cupom;

    public Produto(String nome, String link, float valor) {
        this.nome = nome;
        this.link = link;
        this.valor = valor;
    }

    public String getLink() {
        return link;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    public Cupom getCupom() {
        return cupom;
    }

    public void setCupom(Cupom cupom) {
        this.cupom = cupom;
    }
}
