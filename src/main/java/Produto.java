import java.util.*;

public class Produto {
    private String link;
    private String codigoPromocional;
    private List<ProdutoListener> listenersProdDisponivel;
    private List<ProdutoListener> listenersProdPromocional;
    private boolean disponivel;
    private String categoria;

    public Produto(String link, String categoria) {
        if (link == null || link.isBlank())
            throw new IllegalArgumentException("Link não pode ser nulo ou vazio");
        if (categoria == null || categoria.isBlank())
            throw new IllegalArgumentException("Categoria não pode ser nula ou vazio");

        this.link = link;
        this.categoria = categoria;
        this.codigoPromocional = null;
        this.disponivel = false;
        this.listenersProdDisponivel = new ArrayList<>();
        this.listenersProdPromocional = new ArrayList<>();
    }

    public void setDisponivel() {
        if (disponivel)
            return;
        disponivel = true;
        notificaDisponivel();
    }

    public void setIndisponivel() {
        disponivel = false;
    }

    public void setPromocao(String codigo) {
        this.codigoPromocional = codigo;
        notificaPromocional();
    }

    public void cancelarPromocao() {
        this.codigoPromocional = null;
    }

    public void adicionarDisponivel(ProdutoListener p) {
        if (p == null)
            throw new IllegalArgumentException("Listener nao pode ser nulo");
        listenersProdDisponivel.add(p);
    }

    public void removerDisponivel(ProdutoListener p) {
        listenersProdDisponivel.remove(p);
    }

    public void adicionarPromocional(ProdutoListener p) {
        if (p == null)
            throw new IllegalArgumentException("Listener nao pode ser nulo");
        listenersProdPromocional.add(p);
    }

    public void removerPromocional(ProdutoListener p) {
        listenersProdPromocional.remove(p);
    }

    public String getCategoria() {
        return categoria;
    }

    public String getLink() {
        return link;
    }

    private void notificaDisponivel() {
        ProdutoEvent e = new ProdutoEvent(this, link, null);
        for (ProdutoListener l : new ArrayList<>(listenersProdDisponivel)) {
            l.notificaDisponivel(e);
        }
    }

    private void notificaPromocional() {
        ProdutoEvent e = new ProdutoEvent(this, link, codigoPromocional);
        for (ProdutoListener l : new ArrayList<>(listenersProdPromocional)) {
            l.notificaPromocional(e);
        }
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((link == null) ? 0 : link.hashCode());
        result = prime * result + ((codigoPromocional == null) ? 0 : codigoPromocional.hashCode());
        result = prime * result + (disponivel ? 1231 : 1237);
        result = prime * result + ((categoria == null) ? 0 : categoria.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Produto other = (Produto) obj;
        if (link == null) {
            if (other.link != null)
                return false;
        } else if (!link.equals(other.link))
            return false;
        if (codigoPromocional == null) {
            if (other.codigoPromocional != null)
                return false;
        } else if (!codigoPromocional.equals(other.codigoPromocional))
            return false;
        if (disponivel != other.disponivel)
            return false;
        if (categoria == null) {
            if (other.categoria != null)
                return false;
        } else if (!categoria.equals(other.categoria))
            return false;
        return true;
    }
}
