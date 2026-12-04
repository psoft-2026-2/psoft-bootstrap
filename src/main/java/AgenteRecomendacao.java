public class AgenteRecomendacao extends NotificadoBase {

    private String nome;

    public AgenteRecomendacao() {
        this.nome = "Agente de Recomendação";
    }

    @Override
    public void notificarAgenteRecomendacao() {
        System.out.println(nome + ": novo produto cadastrado no site");
    }
}
