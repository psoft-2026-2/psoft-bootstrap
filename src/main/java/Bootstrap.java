import java.math.BigDecimal;
import java.net.URI;
import java.util.Map;

public class Bootstrap {

    public static void main(String[] args) {
        OfferMonitor monitor = new OfferMonitor();
        LogisticsAgent logistics = new LogisticsAgent(monitor);
        RecommendationAgent recommendations = new RecommendationAgent(monitor);

        ProductAlert.follow(monitor, "teclado", System.out::println);

        URI lojaA = URI.create("https://loja-a.example/teclado");
        URI lojaB = URI.create("https://loja-b.example/teclado");
        Map<String, BigDecimal> fretesLojaA = Map.of(
                "Recife", new BigDecimal("12.00"), "São Paulo", new BigDecimal("25.00"));
        Map<String, BigDecimal> fretesLojaB = Map.of(
                "Recife", new BigDecimal("20.00"), "São Paulo", new BigDecimal("10.00"));

        monitor.update(new Offer("teclado", "periféricos", lojaA, new BigDecimal("120.00"),
                fretesLojaA, false, null));
        monitor.update(new Offer("teclado", "periféricos", lojaB, new BigDecimal("110.00"),
                fretesLojaB, true, null));
        monitor.update(new Offer("teclado", "periféricos", lojaA, new BigDecimal("120.00"),
                fretesLojaA, true, null));
        monitor.update(new Offer("teclado", "periféricos", lojaA, new BigDecimal("99.00"),
                fretesLojaA, true, "TECLADO20"));

        System.out.println("\nOfertas de teclado por frete em Recife");
        for (Offer oferta : monitor.search("teclado", "Recife", true)) {
            System.out.printf("%s | preço R$ %s | frete R$ %s | %s%n",
                    oferta.link(), oferta.price(), oferta.shippingByRegion().get("Recife"),
                    oferta.available() ? "disponível" : "indisponível");
        }

        System.out.println("\nMelhores fretes por região");
        logistics.bestDeliveriesFor("teclado").forEach((regiao, oferta) ->
                System.out.printf("%s: R$ %s (%s)%n", regiao, oferta.shippingByRegion().get(regiao), oferta.link()));

        System.out.println("\nRecomendações de periféricos");
        for (Offer oferta : recommendations.recommendationsFor("periféricos")) {
            System.out.println(oferta.link());
        }
    }
}
