import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao extends ProdutoListenerAdapter {
    private Map<String, List<Produto>> recomendacoes;

    public AgenteRecomendacao() {
        this.recomendacoes = new HashMap<>();
    }

    @Override
    public void produtoEmPromocao(ProdutoEvent p) {
        Produto produto = p.getProduto();
        String categoria = produto.getCategoria();
        List<Produto> lista = recomendacoes.computeIfAbsent(categoria, k -> new ArrayList<>());
        
        if (!lista.contains(produto)) lista.add(produto);
        System.out.println("[Recomendação] Lista de recomendações da categoria " + categoria + " atualizada");
    }
}
