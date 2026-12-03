package atividade7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao implements ProdutoObserver {

    private List<String> categorias;
    private Map<String, List<Produto>> recomendados;

    public AgenteRecomendacao() {
        this.categorias = new ArrayList<>();
        this.recomendados = new HashMap<>();
    }

    @Override
    public void atualizar(ProdutoEvent produtoEvent) {
        if (produtoEvent.getTipo() != TipoEvento.PROMOCAO) {
            return;
        }
        Produto produto = produtoEvent.getProduto();
        for (String categoria : categorias) {
            List<Produto> lista = recomendados.computeIfAbsent(categoria, c -> new ArrayList<>());
            if (!lista.contains(produto)) {
                lista.add(produto);
            }
            System.out.println("[Recomendacao] Categoria " + categoria + ": " + produto.getNome()
                    + " em promocao (codigo " + produtoEvent.getCodigo() + ")");
        }
    }

    public void adicionarCategoria(String categoria) {
        if (!categorias.contains(categoria)) {
            categorias.add(categoria);
        }
    }

    public List<String> getCategorias() {
        return categorias;
    }

    public Map<String, List<Produto>> getRecomendados() {
        return recomendados;
    }
}
