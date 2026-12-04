import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private final String nome;
    private final String email;
    private final List<Alerta> alertas = new ArrayList<>();
    private final List<String> notificacoes = new ArrayList<>();

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    /** O usuário cria um alerta para acompanhar um produto de seu interesse. */
    public Alerta criarAlerta(Produto produto) {
        Alerta alerta = new Alerta(this, produto);
        alertas.add(alerta);
        return alerta;
    }

    public void removerAlerta(Alerta alerta) {
        if (alertas.remove(alerta)) {
            alerta.desativar();
        }
    }

    public void receberNotificacao(String mensagem) {
        notificacoes.add(mensagem);
        System.out.println("[Notificação para " + nome + " <" + email + ">] " + mensagem);
    }

    public String getNome() { return nome; }
    public List<Alerta> getAlertas() { return List.copyOf(alertas); }
    public List<String> getNotificacoes() { return List.copyOf(notificacoes); }
}
