public class Bootstrap {
    public static void main(String[] args) {
        Produto produto = new Produto(20000, 2000, false, "Eletrônicos");
        UsuarioConcreto usuario = new UsuarioConcreto();
        LogisticaConcreto logistica = new LogisticaConcreto();
        RecomendacaoConcreto recomendacao = new RecomendacaoConcreto();

        logistica.adicionarOpcao("Nordeste", "Transportadora A", 1500);
        logistica.adicionarOpcao("Nordeste", "Transportadora B", 1800);
        logistica.adicionarOpcao("Sudeste", "Transportadora B", 1000);
        produto.addListener(usuario);
        produto.addListener(logistica);
        produto.addListener(recomendacao);

        produto.disponivel("https://loja.com/produto");
        produto.promocao("https://loja.com/produto", "PROMO10");

        usuario.getNotificacoes().forEach(System.out::println);
        System.out.println("Melhores entregas: " + logistica.getMelhoresEntregas(produto));
        System.out.println("Recomendados: " + recomendacao.getRecomendados("Eletrônicos").size());
        produto.removeListener(usuario);
    }
}
