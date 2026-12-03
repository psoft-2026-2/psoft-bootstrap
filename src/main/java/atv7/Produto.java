package atv7;

public class Produto {
    private String nome;
    private String link;
    private boolean disponivel;
    private boolean emPromocao;
    private String codigoPromocional;
    private String categoria;

    public Produto(String nome, String link, String categoria) {
        this.nome = nome;
        this.link = link;
        this.categoria = categoria;
    }

    public String getNome() { return nome; }
    public String getLink() { return link; }
    public boolean isDisponivel() { return disponivel; }
    public boolean isEmPromocao() { return emPromocao; }
    public String getCodigoPromocional() { return codigoPromocional; }
    public String getCategoria() { return categoria; }

    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
    public void setEmPromocao(boolean emPromocao) { this.emPromocao = emPromocao; }
    public void setCodigoPromocional(String codigoPromocional) { this.codigoPromocional = codigoPromocional; }
}
