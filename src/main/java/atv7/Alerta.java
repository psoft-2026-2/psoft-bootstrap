package atv7;

import java.util.ArrayList;
import java.util.List;

public class Alerta implements ProdutoListener {

    private final String usuario;
    private final List<String> notificacoes = new ArrayList<>();

    public Alerta(String usuario) {
        this.usuario = usuario;
    }

    @Override
    public void produtoDisponivel(ProdutoEvent e) {
        notificar("O produto " + e.getFonte().getNome()
                + " está disponível! Acesse: " + e.getLink());
    }

    @Override
    public void produtoEmPromocao(ProdutoEvent e) {
        notificar("O produto " + e.getFonte().getNome()
                + " entrou em promoção! Acesse: " + e.getLink()
                + " | Código promocional: " + e.getCodigoPromocional());
    }

    private void notificar(String mensagem) {
        notificacoes.add(mensagem);
        System.out.println("[Alerta -> " + usuario + "] " + mensagem);
    }

    public String getUsuario() {
        return usuario;
    }

    public List<String> getNotificacoes() {
        return List.copyOf(notificacoes);
    }
}
