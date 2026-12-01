import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Kit implements ItensVenda {
    private List<ItensVenda> produtos = new ArrayList<>();

    public void addProduto(Produto produto) {
        produtos.add(produto);
    }

    public void addKit(Kit kit) {
        if (kit == null) {
            throw new IllegalArgumentException("Kit nao pode ser nulo");
        }
        if (kit == this || kit.contem(this)) {
            throw new IllegalArgumentException("Nao e permitido criar ciclo entre kits");
        }
        produtos.add(kit);
    }

    public void removerKit(Kit kit) {
        produtos.remove(kit);
    }

    private boolean contem(Kit alvo) {
        for (ItensVenda item : produtos) {
            if (item == alvo) return true;
            if (item instanceof Kit && ((Kit) item).contem(alvo)) return true;
        }
        return false;
    }

    public void removerProduto(Produto produto) {
        produtos.remove(produto);
    }

    @Override
    public BigDecimal getPreco() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItensVenda produto : produtos) {
            total = total.add(produto.getPreco());
        }
        return total;
    }
}
