import java.util.HashMap;
import java.util.Map;

final class LogisticsAgent implements OfferMonitor.Observer {

    private final OfferMonitor monitor;
    private final Map<String, Map<String, Offer>> deliveries = new HashMap<>();

    LogisticsAgent(OfferMonitor monitor) {
        this.monitor = monitor;
        monitor.subscribe(OfferMonitor.EventType.AVAILABLE, this);
    }

    @Override
    public void update(Offer changedOffer) {
        Map<String, Offer> bestByRegion = new HashMap<>();
        for (Offer offer : monitor.offersFor(changedOffer.productId())) {
            if (!offer.available()) {
                continue;
            }
            for (String region : offer.shippingByRegion().keySet()) {
                bestByRegion.merge(region, offer, (best, candidate) ->
                        candidate.shippingByRegion().get(region).compareTo(best.shippingByRegion().get(region)) < 0
                                ? candidate : best);
            }
        }
        deliveries.put(changedOffer.productId(), Map.copyOf(bestByRegion));
    }

    Map<String, Offer> bestDeliveriesFor(String productId) {
        return deliveries.getOrDefault(productId, Map.of());
    }
}
