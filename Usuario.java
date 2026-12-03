import java.util.*;

public class Usuario {
    private final String nome;
    private final Map<Produto, Alerta> alertas = new HashMap<>();

    public Usuario(String nome) { this.nome = nome; }

    public void criarAlerta(Produto produto) {
        if (alertas.containsKey(produto)) return;
        Alerta alerta = new Alerta(this, produto);
        alertas.put(produto, alerta);
        produto.registrar(TipoEvento.DISPONIVEL, alerta);
        produto.registrar(TipoEvento.PROMOCAO, alerta);
    }

    public void cancelarAlerta(Produto produto) {
        Alerta alerta = alertas.remove(produto);
        if (alerta == null) return;
        produto.remover(TipoEvento.DISPONIVEL, alerta);
        produto.remover(TipoEvento.PROMOCAO, alerta);
    }

    public void receberNotificacao(String mensagem) {
        System.out.println("[Notificação para " + nome + "] " + mensagem);
    }

    public String getNome() { return nome; }
}