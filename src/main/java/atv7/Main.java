package atv7;

public class Main {
    public static void main(String[] args) {
        Produto notebook = new Produto("Notebook X", "https://loja.com/notebook-x", "Informatica");
        Usuario ana = new Usuario("Ana", "ana@email.com");
        Usuario beto = new Usuario("Beto", "beto@email.com");

        AlertaUsuario alertaUsuario = new AlertaUsuario();
        alertaUsuario.addAlerta(new Alerta(ana, notebook));
        alertaUsuario.addAlerta(new Alerta(beto, notebook));

        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        MonitorProduto monitor = new MonitorProduto();
        monitor.addObserver(alertaUsuario);
        monitor.addObserver(logistica);
        monitor.addObserver(recomendacao);

        System.out.println("== Produto disponivel ==");
        monitor.produtoDisponivel(notebook);

        System.out.println("== Produto em promocao ==");
        monitor.produtoEmPromocao(notebook, "PROMO10");

        System.out.println("== Recomendacao removida ==");
        monitor.removeObserver(recomendacao);
        monitor.produtoEmPromocao(notebook, "PROMO20");
    }
}
