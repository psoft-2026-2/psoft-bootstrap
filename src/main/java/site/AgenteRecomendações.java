package site;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao implements AlertaProduto {
    private Map<String, List<Produto>> recomendacoes = new HashMap<>();
    @Override
    public void atualizar(Produto produto, Loja loja, String evento) {
        List<Produto> produtos = recomendacoes.computeIfAbsent(produto.getCategoria(), categoria -> new ArrayList<>());
        if (!produtos.contains(produto)) {
            produtos.add(produto);
        }
    }
    public List<Produto> getRecomendacoes(String categoria) {
        return recomendacoes.getOrDefault(categoria, new ArrayList<>());
    }
}
