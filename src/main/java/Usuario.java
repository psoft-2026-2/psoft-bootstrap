import java.util.ArrayList;
import java.util.List;

public class Usuario implements ProdutoListener {

    private final String nome;
    private final String email;
    private final List<String> notificacoes;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.notificacoes = new ArrayList<>();
    }

    public void criarAlerta(Produto produto) {
        produto.addListener(this);
    }

    public void removerAlerta(Produto produto) {
        produto.removeListener(this);
    }

    @Override
    public void produtoDisponivel(ProdutoEvent event) {
        Produto produto = event.getProduto();
        String mensagem = String.format(
                "[%s] Produto disponível: %s - Acesse em: %s",
                nome, produto.getNome(), event.getLink());
        notificacoes.add(mensagem);
    }

    @Override
    public void produtoEmPromocao(ProdutoEvent event) {
        Produto produto = event.getProduto();
        String mensagem = String.format(
                "[%s] Produto em promoção: %s - Acesse em: %s | Código promocional: %s",
                nome,
                produto.getNome(),
                event.getLink(),
                event.getCodigoPromocional());
        notificacoes.add(mensagem);
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getNotificacoes() {
        return notificacoes;
    }
}
