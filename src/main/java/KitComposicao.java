import java.util.ArrayList;
import java.util.List;

public class KitComposicao implements Kit {

    private String nome;
    private List<Kit> itens = new ArrayList<>();

    public KitComposicao(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void addProduto(Produto produto) {
        itens.add(new KitFolha(produto));
    }

    public void addKit(Kit kit) {
        itens.add(kit);
    }

    public void removeProduto(String nomeProduto) {
        for (int i = 0; i < itens.size(); i++) {
            Kit item = itens.get(i);
            if (item instanceof KitFolha
                    && ((KitFolha) item).getProduto().getNome().equals(nomeProduto)) {
                itens.remove(i);
                return;
            }
        }
    }

    public void removeProdutoKit(Kit kit) {
        itens.remove(kit);
    }

    @Override
    public double calculaPreco() {
        double total = 0;
        for (Kit item : itens) {
            total += item.calculaPreco();
        }
        return total;
    }

    public void listaComposicao() {
        System.out.println("Kit: " + nome);
        for (Kit item : itens) {
            if (item instanceof KitFolha) {
                Produto produto = ((KitFolha) item).getProduto();
                System.out.println(" - " + produto.getNome() + ": R$ " + produto.getPreco());
            } else if (item instanceof KitComposicao) {
                KitComposicao subKit = (KitComposicao) item;
                System.out.println(" - [sub-kit] " + subKit.getNome() + ": R$ " + subKit.calculaPreco());
            }
        }
        System.out.println(" Total: R$ " + calculaPreco());
    }
}
