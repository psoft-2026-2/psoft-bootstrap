import java.util.ArrayList;
import java.util.List;

public class Recomendacao implements ProdutoObserver {

    private List<Produto> recomendados = new ArrayList<>();

    @Override
    public void atualizar(ProdutoEvento evento) {

        if (evento.getTipo() == TipoEvento.PROMOCAO) {

            adicionarRecomendado(evento.getProduto());

        }
    }

    public void adicionarRecomendado(Produto produto) {

        if (!recomendados.contains(produto)) {

            recomendados.add(produto);

            System.out.println(
                "Recomendação: produto "
                + produto.getNome()
                + " adicionado à lista de recomendados!"
            );
        }
    }
}
