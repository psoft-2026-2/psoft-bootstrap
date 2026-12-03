import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class RecommendationAgent implements OfferMonitor.Observer {

    private final OfferMonitor monitor;
    private final Map<String, List<Offer>> recommendations = new HashMap<>();

    RecommendationAgent(OfferMonitor monitor) {
        this.monitor = monitor;
        monitor.subscribe(OfferMonitor.EventType.PROMOTION, this);
    }

    @Override
    public void update(Offer changedOffer) {
        Map<String, Offer> bestByProduct = new LinkedHashMap<>();
        monitor.offersInCategory(changedOffer.category()).stream()
                .filter(offer -> offer.promoCode() != null)
                .sorted(Comparator.comparing(Offer::available).reversed().thenComparing(Offer::price))
                .forEach(offer -> bestByProduct.putIfAbsent(offer.productId(), offer));
        recommendations.put(changedOffer.category(), List.copyOf(bestByProduct.values()));
    }

    List<Offer> recommendationsFor(String category) {
        return recommendations.getOrDefault(category, List.of());
    }
}
