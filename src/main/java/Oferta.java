public class Oferta {

    private double preco;
    private double frete;
    private boolean disponivel;
    private boolean emPromocao;
    private String codigoPromocional;
    private String link;
    private Loja loja;

    public Oferta(
        double preco,
        double frete,
        String link,
        Loja loja
    ) {
        this.preco = preco;
        this.frete = frete;
        this.link = link;
        this.loja = loja;
        this.disponivel = false;
        this.emPromocao = false;
    }

    public double getPreco() {
        return preco;
    }

    public double getFrete() {
        return frete;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public boolean isEmPromocao() {
        return emPromocao;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    public String getLink() {
        return link;
    }

    public Loja getLoja() {
        return loja;
    }

    public void atualizarPreco(double preco) {
        this.preco = preco;
    }

    public void alterarDisponibilidade(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void ativarPromocao(String codigo) {
        this.emPromocao = true;
        this.codigoPromocional = codigo;
    }
}