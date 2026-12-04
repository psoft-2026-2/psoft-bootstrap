import java.util.ArrayList;
import java.util.List;

public class Produto {

    private final String nome;
    private double preco;
    private boolean disponivel;
    private String codigoPromo;
    private final String linkProduto;

    private final List<ObserverDisponivel> observersDisponivel = new ArrayList<>();
    private final List<ObserverPromo> observersPromo = new ArrayList<>();

    public Produto(String nome, double preco, String linkProduto) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("O preço do produto não pode ser negativo.");
        }
        if (linkProduto == null || linkProduto.isBlank()) {
            throw new IllegalArgumentException("O link do produto é obrigatório.");
        }
        this.nome = nome;
        this.preco = preco;
        this.linkProduto = linkProduto;
        this.disponivel = false;
        this.codigoPromo = null;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public String getCodigoPromo() {
        return codigoPromo;
    }

    public String getLinkProduto() {
        return linkProduto;
    }

    public boolean emPromocao() {
        return codigoPromo != null;
    }

    public void setDisponivel(boolean disponivel) {
        boolean passouAEstarDisponivel = !this.disponivel && disponivel;
        this.disponivel = disponivel;
        if (passouAEstarDisponivel) {
            notificaDisponivel();
        }
    }

    public void setCodigoPromo(String codigo) {
        String novoCodigo = (codigo == null || codigo.isBlank()) ? null : codigo;
        boolean entrouEmPromocao = novoCodigo != null && !novoCodigo.equals(this.codigoPromo);
        this.codigoPromo = novoCodigo;
        if (entrouEmPromocao) {
            notificaPromocao();
        }
    }

    public void adicionaObserverDisponivel(ObserverDisponivel observer) {
        if (observer != null && !observersDisponivel.contains(observer)) {
            observersDisponivel.add(observer);
        }
    }

    public void removeObserverDisponivel(ObserverDisponivel observer) {
        observersDisponivel.remove(observer);
    }

    public void adicionaObserverPromo(ObserverPromo observer) {
        if (observer != null && !observersPromo.contains(observer)) {
            observersPromo.add(observer);
        }
    }

    public void removeObserverPromo(ObserverPromo observer) {
        observersPromo.remove(observer);
    }

    private void notificaDisponivel() {
        for (ObserverDisponivel observer : new ArrayList<>(observersDisponivel)) {
            System.out.println(observer.notificaDisponivel(this));
        }
    }

    private void notificaPromocao() {
        for (ObserverPromo observer : new ArrayList<>(observersPromo)) {
            System.out.println(observer.notificaPromocao(this));
        }
    }

    @Override
    public String toString() {
        return nome;
    }
}
