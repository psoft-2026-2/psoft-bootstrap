import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Produto {

    private final String nome;
    private final String link;
    private boolean disponivel;
    private String codigoPromocional;
    private final List<ProdutoListener> listeners;

    public Produto(String nome, String link) {
        this.nome = Objects.requireNonNull(nome);
        this.link = Objects.requireNonNull(link);
        this.disponivel = false;
        this.codigoPromocional = null;
        this.listeners = new ArrayList<>();
    }

    public void disponibilizar() {
        if (!disponivel) {
            disponivel = true;

            ProdutoEvent evento = new ProdutoEvent(this, link, null);
            disparaDisponibilidade(evento);
        }
    }

    public void entrarEmPromocao(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "O código promocional deve ser informado."
            );
        }

        if (!codigo.equals(codigoPromocional)) {
            codigoPromocional = codigo;

            ProdutoEvent evento = new ProdutoEvent(
                this,
                link,
                codigoPromocional
            );

            disparaPromocao(evento);
        }
    }

    public void addListener(ProdutoListener l) {
        Objects.requireNonNull(l);

        if (!listeners.contains(l)) {
            listeners.add(l);
        }
    }

    public void removeListener(ProdutoListener l) {
        listeners.remove(l);
    }

    private void disparaDisponibilidade(ProdutoEvent e) {
        for (ProdutoListener listener : new ArrayList<>(listeners)) {
            listener.produtoDisponivel(e);
        }
    }

    private void disparaPromocao(ProdutoEvent e) {
        for (ProdutoListener listener : new ArrayList<>(listeners)) {
            listener.produtoEmPromocao(e);
        }
    }

    public String getNome() {
        return nome;
    }

    public String getLink() {
        return link;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}