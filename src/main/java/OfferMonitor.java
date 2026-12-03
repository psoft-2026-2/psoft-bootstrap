import java.net.URI;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

final class OfferMonitor {

    enum EventType {
        AVAILABLE,
        PROMOTION
    }

    @FunctionalInterface
    interface Observer {
        void update(Offer offer);
    }

    private final Map<URI, Offer> offers = new LinkedHashMap<>();
    private final Map<EventType, List<Observer>> observers = new EnumMap<>(EventType.class);

    Runnable subscribe(EventType eventType, Observer observer) {
        Objects.requireNonNull(observer);
        List<Observer> subscribers = observers.computeIfAbsent(eventType, type -> new ArrayList<>());
        Observer subscription = observer::update;
        subscribers.add(subscription);
        return () -> subscribers.remove(subscription);
    }

    void update(Offer offer) {
        Offer previous = offers.get(offer.link());
        if (previous != null && !previous.productId().equals(offer.productId())) {
            throw new IllegalArgumentException("An offer link must identify the same product");
        }
        offers.put(offer.link(), offer);

        if (offer.available() && (previous == null || !previous.available())) {
            publish(EventType.AVAILABLE, offer);
        }
        if (offer.promoCode() != null && (previous == null || previous.promoCode() == null)) {
            publish(EventType.PROMOTION, offer);
        }
    }

    List<Offer> offersFor(String productId) {
        return offers.values().stream()
                .filter(offer -> offer.productId().equals(productId))
                .sorted(Comparator.comparing(Offer::available).reversed().thenComparing(Offer::price))
                .toList();
    }

    List<Offer> search(String query, String region, boolean sortByShipping) {
        String term = query.strip().toLowerCase(Locale.ROOT);
        Comparator<Offer> order = Comparator.comparing(Offer::available).reversed();
        if (sortByShipping) {
            order = order.thenComparing(offer -> offer.shippingByRegion().get(region),
                    Comparator.nullsLast(Comparator.naturalOrder()));
        }
        return offers.values().stream()
                .filter(offer -> offer.productId().toLowerCase(Locale.ROOT).contains(term))
                .sorted(order.thenComparing(Offer::price))
                .toList();
    }

    List<Offer> offersInCategory(String category) {
        return offers.values().stream()
                .filter(offer -> offer.category().equals(category))
                .toList();
    }

    private void publish(EventType eventType, Offer offer) {
        for (Observer observer : List.copyOf(observers.getOrDefault(eventType, List.of()))) {
            observer.update(offer);
        }
    }
}
