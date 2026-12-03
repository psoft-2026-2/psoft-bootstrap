import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private final String nome;
    private final List<String> notificacoes = new ArrayList<>();

    public Usuario(String nome) {
        this.nome = nome;
    }

    public Alerta criarAlerta(Produto produto) {
        Alerta alerta = new Alerta(this, produto);
        produto.adicionarObservadorDisponibilidade(alerta);
        produto.adicionarObservadorPromocao(alerta);
        return alerta;
    }

    public void cancelarAlerta(Alerta alerta) {
        Produto produto = alerta.getProduto();
        produto.removerObservadorDisponibilidade(alerta);
        produto.removerObservadorPromocao(alerta);
    }

    public void receberNotificacao(String mensagem) {
        notificacoes.add(mensagem);
        System.out.println("[Notificação para " + nome + "] " + mensagem);
    }

    public String getNome() { return nome; }
    public List<String> getNotificacoes() { return notificacoes; }
}