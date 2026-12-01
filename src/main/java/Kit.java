import java.util.ArrayList;
import java.util.List;

public class Kit implements Produto {

    private String nome;
    private String descricao;
    private List<Produto> itens;

    public Kit(String nome, String descricao) {

        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome não pode ser nulo ou em branco");
        if (descricao == null || descricao.isBlank()) throw new IllegalArgumentException("Descricao não pode ser nula ou em branco");

        this.nome = nome;
        this.descricao = descricao;
        this.itens = new ArrayList<>();
    }

    public void adicionar(Produto produto) {
        if (produto == null) throw new IllegalArgumentException("Produto não pode ser nulo");
        if (produto.contem(this)) throw new IllegalArgumentException("Kit não pode conter a si mesmo, direta ou indiretamente");

        itens.add(produto);
    }

    public boolean remover(Produto produto) {
        return itens.remove(produto);
    }

    public List<Produto> getItens() {
        return this.itens;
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
            total += item.getPreco();
        }
        return total;
    }

    @Override
    public String descrever(int nivel) {
        String texto = "  ".repeat(nivel) + "+ " + nome + " (" + descricao + "): R$ " + String.format("%.2f", getPreco()) + "\n";
        for (Produto item : itens) {
            texto += item.descrever(nivel + 1);
        }
        return texto;
    }

    @Override
    public boolean contem(Produto produto) {
        if (this == produto) {
            return true;
        }
        for (Produto item : itens) {
            if (item.contem(produto)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return nome;
    }
}
