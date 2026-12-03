public class Usuario {
    private final String nome;

    public Usuario(String nome) { this.nome = nome; }

    public String getNome() { return nome; }

    public void receberNotificacao(String mensagem) {
        System.out.println("[Notificação para " + nome + "] " + mensagem);
    }

    public AlertaUsuario criarAlerta(Produto produto, TipoAlerta tipo) {
        AlertaUsuario alerta = new AlertaUsuario(this, tipo);
        produto.adicionarObserver(alerta);
        return alerta;
    }
}