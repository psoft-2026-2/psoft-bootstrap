import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao extends Agente {

    private Map<String, List<String>> recomendacoes;

    public AgenteRecomendacao() {
        this.recomendacoes = new HashMap<>();
    }

    @Override
    public void produtoEmPromocao(Alerta alerta) {
        String categoria = alerta.getCategoria();

        if (!recomendacoes.containsKey(categoria)) {
            recomendacoes.put(categoria, new ArrayList<>());
        }

        List<String> produtos = recomendacoes.get(categoria);
        if (!produtos.contains(alerta.getUrl())) {
            produtos.add(alerta.getUrl());
        }

        System.out.println("Agente de Recomendação");
        System.out.println("Categoria: " + categoria);
        System.out.println("Link do produto recomendado: " + alerta.getUrl());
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