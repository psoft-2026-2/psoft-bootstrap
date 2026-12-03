import java.math.BigDecimal;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OfferTests {

    public static void main(String[] args) {
        reportsOnlyRelevantTransitionsAndCancels();
        ordersAvailableOffersByRegionalFreight();
        updatesLogisticsAndRecommendationsByEvent();
        System.out.println("3 testes unitários passaram.");
    }

    private static void reportsOnlyRelevantTransitionsAndCancels() {
        var monitor = new OfferMonitor();
        var alerts = new ArrayList<String>();
        Runnable cancel = ProductAlert.follow(monitor, "teclado", alerts::add);
        monitor.update(offer("mouse", "outra", true, "MOUSE5", "100", "5", "10"));
        monitor.update(offer("teclado", "loja-a", false, null, "120", "5", "10"));
        expect(List.of(), alerts);

        monitor.update(offer("teclado", "loja-a", true, null, "120", "5", "10"));
        Offer promotion = offer("teclado", "loja-a", true, "OFF10", "110", "5", "10");
        monitor.update(promotion);
        monitor.update(promotion);
        cancel.run();
        monitor.update(offer("teclado", "loja-b", true, "OFF20", "100", "5", "10"));

        expect(List.of("Produto disponível: https://loja-a.example/teclado",
                "Produto em promoção: https://loja-a.example/teclado | Código: OFF10"), alerts);
    }

    private static void ordersAvailableOffersByRegionalFreight() {
        var monitor = new OfferMonitor();
        Offer cheapPrice = offer("teclado", "loja-a", true, null, "90", "30", "5");
        Offer cheapShipping = offer("teclado", "loja-b", true, null, "100", "5", "10");
        Offer unavailable = offer("teclado", "loja-c", false, null, "80", "1", "1");
        monitor.update(cheapPrice);
        monitor.update(unavailable);
        monitor.update(cheapShipping);
        monitor.update(offer("mouse", "loja-a", true, null, "60", "1", "1"));

        expect(List.of(cheapPrice, cheapShipping, unavailable), monitor.search(" TECLA ", "Recife", false));
        expect(List.of(cheapShipping, cheapPrice, unavailable), monitor.search("tecla", "Recife", true));
        expect(List.of(cheapPrice, cheapShipping, unavailable), monitor.search("tecla", "Sem frete", true));
    }

    private static void updatesLogisticsAndRecommendationsByEvent() {
        var monitor = new OfferMonitor();
        var logistics = new LogisticsAgent(monitor);
        var recommendations = new RecommendationAgent(monitor);
        Offer storeA = offer("teclado", "loja-a", true, null, "90", "30", "5");
        Offer promotion = offer("teclado", "loja-b", true, "OFF10", "100", "5", "10");
        monitor.update(storeA);
        expect(List.of(), recommendations.recommendationsFor("periféricos"));

        monitor.update(promotion);
        expect(Map.of("Recife", promotion, "São Paulo", storeA), logistics.bestDeliveriesFor("teclado"));
        expect(List.of(promotion), recommendations.recommendationsFor("periféricos"));
        expect(List.of(), recommendations.recommendationsFor("outra categoria"));
    }

    private static Offer offer(String product, String store, boolean available, String code,
                               String price, String recife, String saoPaulo) {
        return new Offer(product, "periféricos", URI.create("https://" + store + ".example/" + product),
                new BigDecimal(price), Map.of("Recife", new BigDecimal(recife), "São Paulo", new BigDecimal(saoPaulo)),
                available, code);
    }

    private static void expect(Object expected, Object actual) {
        if (!java.util.Objects.equals(expected, actual)) {
            throw new AssertionError("Esperado " + expected + "; obtido " + actual);
        }
    }
}
