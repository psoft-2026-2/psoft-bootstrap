import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public interface Listener {
    AtomicInteger ID_GENERATOR = new AtomicInteger(1);

    Integer getId();

    void addProduto(Produto produto);

    void removeProduto(Integer produtoId);

    List<Produto> getProdutos();

    List<String> getNotificacoes();

    void notificar(String mensagem);
}
