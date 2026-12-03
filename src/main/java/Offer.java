import java.math.BigDecimal;
import java.net.URI;
import java.util.Map;
import java.util.Objects;

record Offer(String productId, String category, URI link, BigDecimal price,
             Map<String, BigDecimal> shippingByRegion, boolean available, String promoCode) {

    Offer {
        Objects.requireNonNull(productId);
        Objects.requireNonNull(category);
        Objects.requireNonNull(link);
        Objects.requireNonNull(price);
        shippingByRegion = Map.copyOf(shippingByRegion);
        if (price.signum() < 0 || shippingByRegion.values().stream().anyMatch(cost -> cost.signum() < 0)) {
            throw new IllegalArgumentException("Price and shipping costs must be nonnegative");
        }
        if (promoCode != null && promoCode.isBlank()) {
            throw new IllegalArgumentException("A promotion must have a code");
        }
    }
}
