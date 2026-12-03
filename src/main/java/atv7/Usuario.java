package atv7;

import java.util.ArrayList;
import java.util.List;

public class Usuario implements SiteListener {
    private final List<String> notificacoes = new ArrayList<>();

    @Override
    public void produtoDisponivel(SiteEvent event) {
        notificar("Produto disponível: " + event.getLink());
    }

    @Override
    public void produtoEmPromocao(SiteEvent event) {
        notificar("Produto em promoção: " + event.getLink() + " (código " + event.getCodigo() + ")");
    }

    public List<String> getNotificacoes() {
        return List.copyOf(notificacoes);
    }

    private void notificar(String msg) {
        notificacoes.add(msg);
        System.out.println("[Usuario] " + msg);
    }
}
