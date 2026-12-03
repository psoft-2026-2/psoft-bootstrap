package monitoramento;

public class Notificacao {

    private String mensagem;
    private String linkAcesso;
    private String codigoPromocional;

    public Notificacao(String mensagem, String linkAcesso,
                       String codigoPromocional) {

        this.mensagem = mensagem;
        this.linkAcesso = linkAcesso;
        this.codigoPromocional = codigoPromocional;
    }

    public void enviar(Usuario usuario) {
        usuario.receberNotificacao(this);
    }

    public String getMensagem() {
        return mensagem;
    }

    public String getLinkAcesso() {
        return linkAcesso;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}
