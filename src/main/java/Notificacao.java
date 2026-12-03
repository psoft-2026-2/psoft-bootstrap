public class Notificacao {

    private String mensagem;
    private String link;
    private String codigoPromocional;

    public Notificacao(
        String mensagem,
        String link,
        String codigoPromocional
    ) {
        this.mensagem = mensagem;
        this.link = link;
        this.codigoPromocional = codigoPromocional;
    }

    public void enviar() {
        System.out.println("\nNOTIFICACAO");
        System.out.println(mensagem);
        System.out.println("Link: " + link);

        if (codigoPromocional != null) {
            System.out.println(
                "Codigo promocional: " + codigoPromocional
            );
        }
    }
}