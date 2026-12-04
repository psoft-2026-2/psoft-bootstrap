import java.util.ArrayList;
import java.util.List;

public class Produto {
    private String nome;
    private String categoria;
    private String descricao;
    private double preco;
    private String linkAcesso;
    private List<ProdutoListener> disponivelListeners;
    private List<ProdutoListener> emPromocaoListeners;
    private boolean disponivel;

    public Produto(String nome, String categoria, String descricao, double preco, String linkAcesso) {
        this.nome = nome;
        this.categoria = categoria;
        this.descricao = descricao;
        this.preco = preco;
        this.linkAcesso = linkAcesso;
        this.disponivelListeners = new ArrayList<>();
        this.emPromocaoListeners = new ArrayList<>();
    }

    public void ficarDisponivel() {
        if (disponivel) return;
        disponivel = true;
        disparaDisponivel();
    }

    public void ficarIndisponivel() {
        disponivel = false;
    }

    public void entrarEmPromocao(String cupomPromocao) {
        disparaEmPromocao(cupomPromocao);
    }

    public void adicionarDisponivelListener(ProdutoListener l) {
        this.disponivelListeners.add(l);
    }

    public void removerDisponivelListener(ProdutoListener l) {
        this.disponivelListeners.remove(l);
    }

    public void adicionarEmPromocaoListener(ProdutoListener l) {
        this.emPromocaoListeners.add(l);
    }

    public void removerEmPromocaoListener(ProdutoListener l) {
        this.emPromocaoListeners.remove(l);
    }

    public String getNome() {
        return this.nome;
    }

    public String getCategoria() {
        return this.categoria;
    }

    public String getLinkAcesso() {
        return this.linkAcesso;
    }

    private void disparaDisponivel() {
        ProdutoEvent p = new ProdutoEvent(this);
        for (ProdutoListener l : disponivelListeners) l.produtoDisponivel(p);
    }

    private void disparaEmPromocao(String cupomPromocao) {
        ProdutoEvent p = new ProdutoEvent(this, cupomPromocao);
        for (ProdutoListener l : emPromocaoListeners) l.produtoEmPromocao(p);
    }
}
