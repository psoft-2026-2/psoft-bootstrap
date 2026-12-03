package atv7;

public class Main {
    public static void main(String[] args) {
        Produto notebook = new Produto("Notebook", "https://loja.com/notebook");
        Produto fone = new Produto("Fone", "https://loja.com/fone");

        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();
        for (Produto p : new Produto[] { notebook, fone }) {
            p.addListener(logistica);
            p.addListener(recomendacao);
        }

        // alertas dos usuários: cada um acompanha os produtos do seu interesse
        ProdutoListener ana = new ProdutoListener("Ana");
        ProdutoListener bruno = new ProdutoListener("Bruno");
        notebook.addListener(ana);
        notebook.addListener(bruno);
        fone.addListener(bruno);

        System.out.println("== Notebook fica disponível ==");
        notebook.produtoDisponivel();

        System.out.println("\n== Fone entra em promoção ==");
        fone.produtoPromocao("FONE10");

        System.out.println("\n== Ana remove o alerta; notebook entra em promoção ==");
        notebook.removeListener(ana);
        notebook.produtoPromocao("NOTE15");
    }
}
