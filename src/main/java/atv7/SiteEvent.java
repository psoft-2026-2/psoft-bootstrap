package atv7;

import java.util.Objects;

public class SiteEvent {
    private final String link;
    private final String codigo;

    public SiteEvent(String link, String codigo) {
        this.link = Objects.requireNonNull(link, "link");
        this.codigo = codigo;
    }

    public String getLink() {
        return link;
    }

    /** Código promocional; null quando o evento é de disponibilidade. */
    public String getCodigo() {
        return codigo;
    }
}
