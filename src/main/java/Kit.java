import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kit implements ComponenteCatalogo {
    private final String nome;
    private final String descricao;
    private final List<ComponenteCatalogo> itens = new ArrayList<>();

    public Kit(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public void adicionar(ComponenteCatalogo componente) {
        if (componente == this) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo");
        }
        itens.add(componente);
    }

    public void remover(ComponenteCatalogo componente) {
        itens.remove(componente);
    }

    public List<ComponenteCatalogo> getItens() {
        return Collections.unmodifiableList(itens);
    }

    @Override
    public String getNome() { return nome; }

    @Override
    public String getDescricao() { return descricao; }

    @Override
    public double getPreco() {
        double total = 0;
        for (ComponenteCatalogo item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    @Override
    public void exibirComposicao(String recuo) {
        System.out.println(recuo + "+ Kit: " + nome + " (R$ " + String.format("%.2f", getPreco()) + ")");
        for (ComponenteCatalogo item : itens) {
            item.exibirComposicao(recuo + "    ");
        }
    }
}