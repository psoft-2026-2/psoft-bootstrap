package monitoramento;

public class App {

    public static void main(String[] args) {
        Produto notebook = new Produto("Notebook", "Loja A", "Informática",
                "https://loja-a.com/notebook", 3500.0, 40.0);

        Usuario maria = new Usuario("Maria");
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        maria.criarAlerta(notebook);
        notebook.addListener(logistica);
        notebook.addListener(recomendacao);

        notebook.setDisponivel(true);
        notebook.entrarEmPromocao(3200.0, "NOTE10");

        System.out.println("Recomendados em Informática: " + recomendacao.getRecomendados("Informática").size());
    }
}
