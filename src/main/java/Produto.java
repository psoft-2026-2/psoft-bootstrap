public class Produto {
    private String nome;
    private String desc;
    private double preco;
    private double frete;
    private boolean disponivel;
    private String link;
    private String codigoPromocional;
    private String categoria;

    public Produto(String nome, String desc, double preco, double frete, boolean disponivel,
                   String link, String codigoPromocional, String categoria) {
        this.nome = nome;
        this.desc = desc;
        this.preco = preco;
        this.frete = frete;
        this.disponivel = disponivel;
        this.link = link;
        this.codigoPromocional = codigoPromocional;
        this.categoria = categoria;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getFrete() {
        return frete;
    }

    public void setFrete(double frete) {
        this.frete = frete;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    public void setCodigoPromocional(String codigoPromocional) {
        this.codigoPromocional = codigoPromocional;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
