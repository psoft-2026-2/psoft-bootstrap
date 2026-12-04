import java.util.ArrayList;
import java.util.List;

public class RecomendaListener implements Listener {
    private List<Produto> produtosInteresse;
    private Integer id;
    private String nome;
    private List<String> notificacoes;

    public RecomendaListener(String nome) {
        this.id = Listener.ID_GENERATOR.getAndIncrement();
        this.nome = nome;
        this.produtosInteresse = new ArrayList<>();
        this.notificacoes = new ArrayList<>();
    }

    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public void addProduto(Produto produto) {
        if (produto != null && !produtosInteresse.contains(produto)) {
            produtosInteresse.add(produto);
        }
    }

    @Override
    public void removeProduto(Integer produtoId) {
        if (produtoId != null) {
            produtosInteresse.removeIf(p -> produtoId.equals(p.getId()));
        }
    }

    @Override
    public List<Produto> getProdutos() {
        return produtosInteresse;
    }

    @Override
    public List<String> getNotificacoes() {
        return notificacoes;
    }

    @Override
    public void notificar(String mensagem) {
        notificacoes.add("[Recomendacao] " + nome + ": " + mensagem);
    }
}
