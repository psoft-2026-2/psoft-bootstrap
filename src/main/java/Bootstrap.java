public class Bootstrap {

    public static void main(String[] args) {

        System.out.println("Loja de Equipamentos");

        Produto notebook = new Produto("Notebook", 3000.0);

        AlertaUsuario alertaUsuario = new AlertaUsuario();
        AgenteLogistica agenteLogistica = new AgenteLogistica();
        AgenteRecomendacao agenteRecomendacao = new AgenteRecomendacao();

        notebook.addListener(alertaUsuario);
        notebook.addListener(agenteLogistica);
        notebook.addListener(agenteRecomendacao);

        System.out.println("--- Produto fica disponivel ---");
        notebook.ficarDisponivel("https://loja.com/notebook");

        System.out.println("--- Produto entra em promocao ---");
        notebook.entrarEmPromocao("https://loja.com/notebook", "PROMO10");

        notebook.removeListener(alertaUsuario);
        System.out.println("--- Usuario removeu o alerta; nova promocao ---");
        notebook.entrarEmPromocao("https://loja.com/notebook", "PROMO20");
    }
}