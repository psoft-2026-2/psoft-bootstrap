import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecomendacaoConcreto extends ProdutoListenerAdapter {
    private final Map<String, List<Produto>> recomendados = new HashMap<>();

    public List<Produto> getRecomendados(String categoria) {
        return recomendados.getOrDefault(categoria, List.of()).stream()
                .filter(Produto::isEmPromocao).toList();
    }

    @Override
    public void alertaPromocao(AlertaEvent evento) {
        Produto produto = evento.getProduto();
        List<Produto> produtos = recomendados.computeIfAbsent(produto.getCategoria(), chave -> new ArrayList<>());
        if (!produtos.contains(produto)) produtos.add(produto);
    }
}
