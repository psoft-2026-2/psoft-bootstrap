public class Demo {

    public static void main(String[] args) {

        Produto smartphone = new Produto("Smartphone XYZ",
                "https://loja.com.br/smartphone-xyz", "Eletronicos");

        MonitorProdutos monitor = new MonitorProdutos();
        monitor.verificarLojas();

        Usuario usuario1 = new Usuario("Maria");
        Usuario usuario2 = new Usuario("Joao");
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        usuario1.seguirProduto(smartphone);
        usuario2.seguirProduto(smartphone);
        smartphone.adicionarDisponibilidade(logistica);
        smartphone.adicionarPromocao(recomendacao);

        System.out.println("=== Produto passa a estar disponivel ===");
        smartphone.setDisponivel(true);

        System.out.println();
        System.out.println("=== Produto entra em promocao ===");
        smartphone.setPromocao("ECONOMIZE10");

        System.out.println();
        System.out.println("=== Usuario cancela alerta ===");
        smartphone.removerDisponibilidade(usuario2);
        smartphone.removerPromocao(usuario2);
        smartphone.setDisponivel(false);
        smartphone.setDisponivel(true);
    }
}
