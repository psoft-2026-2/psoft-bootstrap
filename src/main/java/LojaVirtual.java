import java.util.ArrayList;
import java.util.List;

public class LojaVirtual {
    private List<Produto> catalogo;

    public LojaVirtual() {
        this.catalogo = new ArrayList<>();
    }

    public void adicionarCatalogo(Produto produto) {
        catalogo.add(produto);
    }

    public void removerCatalogo(Produto produto) {
        catalogo.remove(produto);
    }

    public void gerenciarCatalogo() {
        for (Produto produto : catalogo) {
            System.out.println("Nome: " + produto.getNome());
            System.out.println("Descrição: " + produto.getDescricao());
            System.out.println("Preço: R$ " + produto.getPreco());
            System.out.println("--------------------");
        }
    }
}
