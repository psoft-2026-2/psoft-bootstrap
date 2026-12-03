package atv7;

public class Alerta {
    private Usuario usuario;
    private Produto produto;

    public Alerta(Usuario usuario, Produto produto) {
        this.usuario = usuario;
        this.produto = produto;
    }

    public Usuario getUsuario() { return usuario; }
    public Produto getProduto() { return produto; }
}
