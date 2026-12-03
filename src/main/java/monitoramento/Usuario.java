package monitoramento;

import monitoramento.observadores.Alerta;

public class Usuario {

    private String nome;
    private String email;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public Alerta criarAlerta(Produto produto) {

        Alerta alerta = new Alerta(this);

        produto.inscrever(alerta);

        return alerta;
    }

    public void receberNotificacao(Notificacao notificacao) {

        System.out.println("\n=== NOVA NOTIFICACAO ===");
        System.out.println("Usuario: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Mensagem: " + notificacao.getMensagem());
        System.out.println("Link: " + notificacao.getLinkAcesso());

        if (notificacao.getCodigoPromocional() != null) {
            System.out.println(
                "Codigo promocional: "
                + notificacao.getCodigoPromocional()
            );
        }
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}
