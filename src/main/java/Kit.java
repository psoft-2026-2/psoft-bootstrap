import java.util.ArrayList;
import java.util.List;

public class Kit implements Produto {
    private String nome;
    private String descricao;
    private List<Produto> itens;

    public Kit(String nome, String descricao, List<Produto> itens) {
        this.nome = nome;
        this.descricao = descricao;
        this.itens = new ArrayList<>(itens);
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
        for (Produto item : itens) {
            total = total + item.getPreco();
        }
        return total;
    }

    public List<Produto> getItens() { // Método que retorna a composição do kit
        return itens;
    }

    public void adicionarProdutoKit(Produto produto) {
        if (produto == this) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo");
        }
        itens.add(produto);
    }

    public void removerProdutoKit(Produto produto) {
        itens.remove(produto);
    }
}
