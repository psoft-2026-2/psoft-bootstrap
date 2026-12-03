import java.util.function.Consumer;

final class ProductAlert {

    static Runnable follow(OfferMonitor monitor, String productId, Consumer<String> notifyUser) {
        Runnable cancelAvailability = monitor.subscribe(OfferMonitor.EventType.AVAILABLE, offer -> {
            if (offer.productId().equals(productId)) {
                notifyUser.accept("Produto disponível: " + offer.link());
            }
        });
        Runnable cancelPromotion = monitor.subscribe(OfferMonitor.EventType.PROMOTION, offer -> {
            if (offer.productId().equals(productId)) {
                notifyUser.accept("Produto em promoção: " + offer.link() + " | Código: " + offer.promoCode());
            }
        });
        return () -> {
            cancelAvailability.run();
            cancelPromotion.run();
        };
    }
}
