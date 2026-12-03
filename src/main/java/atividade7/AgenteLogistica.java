package atividade7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteLogistica implements ProdutoObserver {

    private List<String> regioes;
    private Map<String, String> opcoesEntrega;

    public AgenteLogistica() {
        this.regioes = new ArrayList<>();
        this.opcoesEntrega = new HashMap<>();
    }

    @Override
    public void atualizar(ProdutoEvent produtoEvent) {
        if (produtoEvent.getTipo() != TipoEvento.DISPONIVEL) {
            return;
        }
        Produto produto = produtoEvent.getProduto();
        for (String regiao : regioes) {
            String opcao = calcularMelhorEntrega(produto, regiao);
            opcoesEntrega.put(regiao, opcao);
            System.out.println("[Logistica] " + produto.getNome() + " | Regiao " + regiao + ": " + opcao);
        }
    }

    private String calcularMelhorEntrega(Produto produto, String regiao) {
        int prazo = 1 + Math.abs((produto.getNome() + regiao).hashCode()) % 7;
        return "Entrega expressa, prazo estimado de " + prazo + (prazo == 1 ? " dia util" : " dias uteis");
    }

    public void adicionarRegiao(String regiao) {
        if (!regioes.contains(regiao)) {
            regioes.add(regiao);
        }
    }

    public List<String> getRegioes() {
        return regioes;
    }

    public Map<String, String> getOpcoesEntrega() {
        return opcoesEntrega;
    }
}
