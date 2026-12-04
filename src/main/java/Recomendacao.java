import java.util.ArrayList;
import java.util.List;

public class Recomendacao implements Listener {
    private static Recomendacao instance;
    private final List<Produto> produtosRecomendados;

    private Recomendacao() {
        this.produtosRecomendados = new ArrayList<>();
    }

    public static Recomendacao getInstance() {
        if (instance == null) {
            instance = new Recomendacao();
        }
        return instance;
    }

    public void addProduto(Produto produto) {
        if (!produtosRecomendados.contains(produto)) {
            produtosRecomendados.add(produto);
        }
    }

    public void rmvProduto(Produto produto) {
        produtosRecomendados.remove(produto);
    }

    @Override
    public void evento(Event event) {
        if (event.getTipo() == EnumEvent.PROMOCAO) {
            System.out.println("Recomendação - " + event.getProduto().getNome() + "\nLink: "
                    + event.getLink() + "\nCupom: " + event.getCodigo());
            addProduto(event.getProduto());
        }
    }
}