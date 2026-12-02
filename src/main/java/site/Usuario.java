package site;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Usuario implements AlertaProduto {
    private List<String> notificacoes = new ArrayList<>();
    @Override
    public void atualizar(Produto produto, Loja loja, String evento) {
        if (evento.equals("DISPONIVEL")) {
            String notificacao = "Produto disponível: " + produto.getNome() + " | Loja: " + loja.getNome()
                + " | Preço: R$ " + loja.getPreco() + " | Link: " + loja.getLink();
            notificacoes.add(notificacao);
        }
        if (evento.equals("PROMOCAO")) {
            String notificacao = "Produto em promoção: " + produto.getNome() + " | Loja: " + loja.getNome()
                + " | Preço: R$ " + loja.getPreco() + " | Link: " + loja.getLink() + " | Código promocional: "
                + loja.getCodigoPromocional();
            notificacoes.add(notificacao);
        }
    }
    public List<String> getNotificacoes() {
        return Collections.unmodifiableList(notificacoes);
    }
}
