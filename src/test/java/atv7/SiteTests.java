package atv7;

public class SiteTests {
    static int entregas, recomendacoes;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError(name);
        System.out.println("OK  " + name);
    }

    static void expectNpe(Runnable r, String name) {
        try { r.run(); } catch (NullPointerException e) { check(true, name); return; }
        throw new AssertionError(name);
    }

    static Site site;
    static Usuario u;
    static AgenteLogisticaAdapter adapter;

    static void setup() {
        entregas = 0; recomendacoes = 0;
        site = new Site();
        u = new Usuario();
        adapter = new AgenteLogisticaAdapter(
            new AgenteEntregas() { public void calcularEntrega() { entregas++; } },
            new AgenteRecomendador() { public void atualizarRecomendacoes() { recomendacoes++; } });
        site.addListener(u);
        site.addListener(adapter);
    }

    public static void main(String[] a) {
        setup();
        site.produtoDisponivel("http://loja/p1");
        check(u.getNotificacoes().equals(java.util.List.of("Produto disponível: http://loja/p1")), "usuario recebe link na disponibilidade");
        check(entregas == 1, "entregas acionado na disponibilidade");
        check(recomendacoes == 0, "recomendador NAO acionado na disponibilidade");

        setup();
        site.produtoEmPromocao("http://loja/p2", "PROMO10");
        check(u.getNotificacoes().equals(java.util.List.of("Produto em promoção: http://loja/p2 (código PROMO10)")), "usuario recebe link e codigo na promocao");
        check(recomendacoes == 1, "recomendador acionado na promocao");
        check(entregas == 0, "entregas NAO acionado na promocao");

        setup();
        Usuario u2 = new Usuario();
        site.addListener(u2);
        site.produtoDisponivel("x");
        check(u.getNotificacoes().size() == 1 && u2.getNotificacoes().size() == 1, "varios listeners notificados");

        setup();
        site.removeListener(u);
        site.produtoDisponivel("x");
        check(u.getNotificacoes().isEmpty() && entregas == 1, "listener removido nao e notificado");

        setup();
        expectNpe(() -> site.addListener(null), "addListener(null) lanca NPE");
        expectNpe(() -> new SiteEvent(null, "c"), "SiteEvent com link null lanca NPE");
        expectNpe(() -> new AgenteLogisticaAdapter(null, new AgenteRecomendador()), "adapter sem entregas lanca NPE");
        System.out.println("TODOS OS TESTES PASSARAM");
    }
}
