public class Usuario {

    private Long id;
    private String nome;
    private String email;

    public Usuario(Long id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public void criarAlerta(Produto produto) {
        Alerta alerta = new Alerta(this, produto);

        produto.adicionarObservador(alerta);

        System.out.println(
            nome + " criou um alerta para " + produto.getNome()
        );
    }

    public void receberNotificacao(Notificacao notificacao) {
        notificacao.enviar();
    }
}