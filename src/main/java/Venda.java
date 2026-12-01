import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Venda {
    private List<ItensVenda> itens;
    private BigDecimal preco;

    public Venda() {
        this.itens = new ArrayList<>();
        this.preco = BigDecimal.ZERO;
    }

    public BigDecimal calculaPreco() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItensVenda item : itens) {
            total = total.add(item.getPreco());
        }
        return total;
    }

    public BigDecimal getPreco() {
        preco = calculaPreco();
        return preco;
    }

    public void addProduto(Produto produto) {
        itens.add(produto);
    }

    public void addKit(Kit kit) {
        itens.add(kit);
    }

    public String pagar() {
        preco = calculaPreco();
        return "Venda paga no valor de " + preco;
    }
}
