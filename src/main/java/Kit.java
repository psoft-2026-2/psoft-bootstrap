import java.util.ArrayList;
import java.util.List;

public class Kit implements Produto{
    private String nome;
    private String desc;
    private List<Produto> produtos;

    public Kit(String nome, String desc) {
        this.nome = nome;
        this.desc = desc;
        this.produtos = new ArrayList<Produto>();
    }

    public double getPreco() {
        double precoTotal = 0;
        for (Produto produto : produtos)
            precoTotal += produto.getPreco();
        return precoTotal;
    }

    public List<Produto> getComposicao() {
        return this.produtos;
    }

    public void addProduto(Produto produto) {
        this.produtos.add(produto);
    }

    public boolean removeProduto(double ID) {
        return produtos.remove(ID);
    }

    public String getNome() {
        return nome;
    }

    public String getDesc() {
        return desc;
    }
}
