package site;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AgenteLogistica implements AlertaProduto {
    private Map<String, Loja> melhoresOpcoes = new HashMap<>();
    @Override
    public void atualizar(Produto produto, Loja loja, String evento) {
        Set<String> regioes = new HashSet<>(loja.getRegioes());
        for (String regiao : regioes) {
            Double frete = loja.getFrete(regiao);
            Loja melhorOpcao = melhoresOpcoes.get(regiao);
            if (melhorOpcao == null || frete < melhorOpcao.getFrete(regiao)) {
                melhoresOpcoes.put(regiao, loja);
            }
        }
    }
    public Loja getMelhorOpcao(String regiao) {
        return melhoresOpcoes.get(regiao);
    }
    public Map<String, Loja> getMelhoresOpcoes() {
        return melhoresOpcoes;
    }
}
