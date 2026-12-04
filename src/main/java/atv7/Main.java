package atv7;

public class Main {

    public static void main(String[] args) {
        ProdutoSource notebook = new ProdutoSource("Notebook X", "Informática", "Loja A",
                "https://loja-a.com/notebook-x", 3500.0, 40.0);
        ProdutoSource livro = new ProdutoSource("Livro Java", "Livros", "Loja B",
                "https://loja-b.com/livro-java", 90.0, 15.0);

        AgenteDeLogistica logistica = new AgenteDeLogistica();
        AgenteDeRecomendacao recomendacao = new AgenteDeRecomendacao();
        Usuario ana = new Usuario("Ana", "ana@exemplo.com");

        // Agentes acompanham todos os produtos
        for (ProdutoSource p : new ProdutoSource[]{notebook, livro}) {
            p.addProdutoListener(logistica);
            p.addProdutoListener(recomendacao);
        }
        // Usuária cria alerta só para o notebook
        ana.criarAlerta(notebook);

        System.out.println("== Notebook fica disponível ==");
        notebook.setDisponivel(true);

        System.out.println("\n== Notebook entra em promoção ==");
        notebook.iniciarPromocao(2999.0, "NOTE10");

        System.out.println("\n== Livro entra em promoção (Ana não acompanha) ==");
        livro.iniciarPromocao(70.0, "LIVRO20");

        System.out.println("\n== Ana remove o alerta; nova disponibilidade não a notifica ==");
        ana.removerAlerta(notebook);
        notebook.setDisponivel(false);
        notebook.setDisponivel(true);

        System.out.println("\nTotal de notificações da Ana: " + ana.getNotificacoes().size());
    }
}
