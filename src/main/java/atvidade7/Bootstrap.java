package atvidade7; 

public class Bootstrap {

    public static void main(String[] args) {
        Produto monitor = new Produto(
                "Monitor Ultrawide 29\"",
                1499.90,
                "https://loja.com/monitor-ultrawide",
                false
        );

        Usuario maria = new Usuario("Maria Silva", "123.456.789-00");
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        // Inscrevendo os observadores conforme o interesse de cada um
        monitor.adicionarObs(TipoEvento.DISPONIVEL, maria);
        monitor.adicionarObs(TipoEvento.PROMOCAO, maria);
        monitor.adicionarObs(TipoEvento.DISPONIVEL, logistica);
        monitor.adicionarObs(TipoEvento.PROMOCAO, recomendacao);

        System.out.println("=== Evento 1: Produto fica disponível ===");
        monitor.setDisponivel(true);

        System.out.println("\n=== Evento 2: Produto entra em promoção ===");
        monitor.aplicarPromocao(1199.90, "MONITOR20");
    }
        
}
