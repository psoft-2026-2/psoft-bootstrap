public class ProdutoPromocaoEvent {
    private String link;
    private String codigo;

    public ProdutoPromocaoEvent(String codigo, String link) {
        this.codigo = codigo;
        this.link = link;
    }

    public String getLink() {
        return  this.link;
    }

    public String getCodigo() {
        return  this.codigo;
    }
}
