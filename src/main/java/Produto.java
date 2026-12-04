import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Produto {
    private int preco;
    private int frete;
    private boolean disponivel;
    private boolean emPromocao;
    private String categoria;
    private final List<ProdutoListener> listeners = new ArrayList<>();

    public Produto(int preco, int frete, boolean disponivel) {
        this(preco, frete, disponivel, "Geral");
    }

    public Produto(int preco, int frete, boolean disponivel, String categoria) {
        setPreco(preco);
        setFrete(frete);
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Categoria obrigatória.");
        }
        this.disponivel = disponivel;
        this.categoria = categoria;
    }

    public int getPreco() { return preco; }
    public int getFrete() { return frete; }
    public boolean isDisponivel() { return disponivel; }
    public boolean isEmPromocao() { return emPromocao; }
    public String getCategoria() { return categoria; }

    public void setPreco(int preco) {
        if (preco < 0) throw new IllegalArgumentException("Preço não pode ser negativo.");
        this.preco = preco;
    }

    public void setFrete(int frete) {
        if (frete < 0) throw new IllegalArgumentException("Frete não pode ser negativo.");
        this.frete = frete;
    }

    public void addListener(ProdutoListener listener) {
        Objects.requireNonNull(listener, "Listener obrigatório.");
        if (!listeners.contains(listener)) listeners.add(listener);
    }

    public void removeListener(ProdutoListener listener) {
        listeners.remove(listener);
    }

    public void disponivel(String link) {
        validarTexto(link);
        if (disponivel) return;
        disponivel = true;
        AlertaEvent evento = new AlertaEvent(link, null, this);
        for (ProdutoListener listener : List.copyOf(listeners)) {
            alertaDisponivel(listener, evento);
        }
    }

    public void indisponivel() {
        disponivel = false;
    }

    public void promocao(String link, String codigo) {
        validarTexto(link);
        validarTexto(codigo);
        if (emPromocao) return;
        emPromocao = true;
        AlertaEvent evento = new AlertaEvent(link, codigo, this);
        for (ProdutoListener listener : List.copyOf(listeners)) {
            alertaPromocao(listener, evento);
        }
    }

    public void encerrarPromocao() {
        emPromocao = false;
    }

    private void alertaDisponivel(ProdutoListener listener, AlertaEvent evento) {
        listener.alertaDisponivel(evento);
    }

    private void alertaPromocao(ProdutoListener listener, AlertaEvent evento) {
        listener.alertaPromocao(evento);
    }

    private void validarTexto(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Link e código devem ser informados.");
        }
    }
}
