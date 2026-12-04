import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgentRecomendacao extends ProdutoAdapter {

    private Map<String, List<Produto>> recomendacoes;

    public AgentRecomendacao() {
        this.recomendacoes = new HashMap<>();
    }

    @Override
    public void notificaProdutoPromocao(ProdutoEvent p) {
        Produto produto = p.getProduto();
        List<Produto> lista = this.recomendacoes.computeIfAbsent(p.getCodigo(),
                codigo -> new ArrayList<>());
        if (!lista.contains(produto)) {
            lista.add(produto);
        }
        System.out.println("Lista de produtos recomendados atualizada com o produto em "
                + produto.getLink() + " (código promocional " + p.getCodigo() + ")");
    }
}
