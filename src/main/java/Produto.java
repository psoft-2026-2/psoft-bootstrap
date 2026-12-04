import java.util.ArrayList;
import java.util.List;

public class Produto {
    private final int id;
    private final int categoria;
    private final String nome;
    private String descricao;
    private double preco;
    private String link;
    private final List<Listener> interessados;

    public Produto(int id, int categoria, String nome, String descricao, double preco, String link) {
        this.id = id;
        this.categoria = categoria;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.link = link;
        this.interessados = new ArrayList<>();
    }

    public void addListener(Listener listener) {
        if (!interessados.contains(listener)) {
            interessados.add(listener);
        }
    }

    public void rmvListener(Listener listener) {
        interessados.remove(listener);
    }

    public void iniciarPromocao(String codigo) {
        Event event = new Event(EnumEvent.PROMOCAO, this, codigo);
        notificarTodos(event);
    }

    public void notificarDisponibilidade() {
        Event event = new Event(EnumEvent.DISPONIBILIDADE, this);
        notificarTodos(event);
    }

    private void notificarTodos(Event event) {
        for (Listener listener : interessados) {
            listener.evento(event);
        }
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }
}