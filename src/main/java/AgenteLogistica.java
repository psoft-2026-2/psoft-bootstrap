public class AgenteLogistica extends NotificadoBase {

    private String nome;

    public AgenteLogistica() {
        this.nome = "Agente de Logística";
    }

    @Override
    public void notificarAgenteLogistica() {
        System.out.println(nome + ": novo produto cadastrado no site");
    }
}
