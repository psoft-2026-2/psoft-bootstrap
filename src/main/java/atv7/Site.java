package atv7;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Site {
    private final List<SiteListener> listeners = new ArrayList<>();

    public void addListener(SiteListener listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    public void removeListener(SiteListener listener) {
        listeners.remove(listener);
    }

    public void produtoDisponivel(String link) {
        produtoFicouDisponivel(new SiteEvent(link, null));
    }

    public void produtoEmPromocao(String link, String codigo) {
        produtoFicouEmPromocao(new SiteEvent(link, codigo));
    }

    private void produtoFicouDisponivel(SiteEvent event) {
        for (SiteListener l : List.copyOf(listeners)) {
            l.produtoDisponivel(event);
        }
    }

    private void produtoFicouEmPromocao(SiteEvent event) {
        for (SiteListener l : List.copyOf(listeners)) {
            l.produtoEmPromocao(event);
        }
    }
}
