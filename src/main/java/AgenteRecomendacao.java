import java.util.*;

public class AgenteRecomendacao extends AgentAdapter {
    private Map<String, List<Produto>> recomendados;

    public AgenteRecomendacao() {
        this.recomendados = new HashMap<>();
    }

    @Override
    public void notificaPromocional(ProdutoEvent e) {
        Produto produto = e.getProduto();
        String categoria = produto.getCategoria();
        List<Produto> lista = recomendados.computeIfAbsent(categoria, c -> new ArrayList<>());
        if (!lista.contains(produto)) {
            lista.add(produto);
        }
        System.out.println("[Recomendacao] Lista de recomendados da categoria " + categoria
                + " atualizada (" + lista.size() + " produto(s))");
    }
}
