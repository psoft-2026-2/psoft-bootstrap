import java.util.ArrayList;
import java.util.List;

public class ProdutoComp implements Produto {

    private String nome;
    private String descricao;
    private List<Produto> itens = new ArrayList<>();

    public ProdutoComp(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public void adicionar(Produto p) {
        itens.add(p);
    }

    public void remover(Produto p) {
        itens.remove(p);
    }

    public List<Produto> getComposicao() {
        return itens;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public double getPreco() {
        double total = 0;
        for (Produto p : itens) {
            total += p.getPreco();
        }
        return total;
    }
}
