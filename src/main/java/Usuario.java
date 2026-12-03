import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Usuario implements ObservadorDisponibilidade, ObservadorPromocao {
    private String nome;
    private List<String> notificacoes;

    public Usuario(String nome) {
        this.nome = nome;
        this.notificacoes = new ArrayList<>();
    }

    public void criarAlertaDisponibilidade(Produto produto) {
        produto.adicionarObservadorDisponibilidade(this);
    }

    public void criarAlertaPromocao(Produto produto) {
        produto.adicionarObservadorPromocao(this);
    }

    @Override
    public void notificarDisponibilidade(Produto produto) {
        String mensagem = String.format(
            "[%s] O produto '%s' está disponível! Acesse em: %s",
            nome, produto.getNome(), produto.getLink()
        );
        notificacoes.add(mensagem);
        System.out.println(mensagem);
    }

    @Override
    public void notificarPromocao(Produto produto) {
        String mensagem = String.format(
            "[%s] O produto '%s' entrou em promoção (R$ %.2f)! Acesse em: %s | Cupom: %s",
            nome, produto.getNome(), produto.getPreco(), produto.getLink(), produto.getCodigoPromocional()
        );
        notificacoes.add(mensagem);
        System.out.println(mensagem);
    }

    public String getNome() {
        return nome;
    }

    public List<String> getNotificacoes() {
        return Collections.unmodifiableList(notificacoes);
    }
}
