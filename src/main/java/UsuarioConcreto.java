import java.util.ArrayList;
import java.util.List;

public class UsuarioConcreto implements ProdutoListener {
    private final List<String> notificacoes = new ArrayList<>();

    public List<String> getNotificacoes() { return List.copyOf(notificacoes); }

    @Override
    public void alertaDisponivel(AlertaEvent evento) {
        notificacoes.add("Produto disponível: " + evento.getLink());
    }

    @Override
    public void alertaPromocao(AlertaEvent evento) {
        notificacoes.add("Produto em promoção: " + evento.getLink() + " | Código: " + evento.getCodigo());
    }
}
