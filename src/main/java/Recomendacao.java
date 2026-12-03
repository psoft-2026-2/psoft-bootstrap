import java.util.ArrayList;
import java.util.List;

public class Recomendacao implements Watcher {

    private List<Produto> produtosRecomendados = new ArrayList<>();

    public void atualizarRecomendacoes(Produto produto) {
        produtosRecomendados.add(produto);

        System.out.println("Produto adicionado a lista de recomendacoes!");
    }

    @Override
    public void update(Produto produto, String evento) {

        if (evento.equals("PROMOCAO")) {
            System.out.println("\n[RECOMENDACAO]");
            atualizarRecomendacoes(produto);
        }
    }

    public List<Produto> getProdutosRecomendados() {
        return produtosRecomendados;
    }

    public void setProdutosRecomendados(List<Produto> produtosRecomendados) {
        this.produtosRecomendados = produtosRecomendados;
    }
}