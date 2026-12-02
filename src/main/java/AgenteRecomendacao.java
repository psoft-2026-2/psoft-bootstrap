import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao extends ProductAdapter {

    private Map<String, List<String>> recomendacoes;

    public AgenteRecomendacao() {
        this.recomendacoes = new HashMap<>();
    }

    @Override
    public void entrouPromo(ProductEvent p) {
        String categoria = p.getCategoria();

        if (!recomendacoes.containsKey(categoria)) {
            recomendacoes.put(categoria, new ArrayList<>());
        }

        List<String> produtos = recomendacoes.get(categoria);

        if (!produtos.contains(p.getLink())) {
            produtos.add(p.getLink());
        }

        System.out.println("Agente de Recomendação");
        System.out.println("Categoria: " + categoria);
        System.out.println("Produto recomendado: " + p.getLink());
        System.out.println();
    }

    public void exibirRecomendacoes() {
        for (String categoria : recomendacoes.keySet()) {

            System.out.println("Categoria: " + categoria);

            for (String produto : recomendacoes.get(categoria)) {
                System.out.println(produto);
            }
        }
    }
}
