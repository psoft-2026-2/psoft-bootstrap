package monitoramento;

import java.util.ArrayList;
import java.util.List;

public class Usuario implements ProdutoListener {

    private final String nome;
    private final List<String> notificacoes = new ArrayList<>();

    public Usuario(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        this.nome = nome;
    }

    public void criarAlerta(Produto produto) {
        produto.addListener(this);
    }

    public void removerAlerta(Produto produto) {
        produto.removeListener(this);
    }

    @Override
    public void notificarDisponibilidade(ProdutoEvent evento) {
        receber(String.format("%s está disponível na loja %s: %s",
                evento.getProduto().getNome(), evento.getProduto().getLoja(), evento.getLink()));
    }

    @Override
    public void notificarPromocao(ProdutoEvent evento) {
        receber(String.format("%s entrou em promoção na loja %s: %s (código: %s)",
                evento.getProduto().getNome(), evento.getProduto().getLoja(),
                evento.getLink(), evento.getCodigoPromocional()));
    }

    private void receber(String mensagem) {
        notificacoes.add(mensagem);
        System.out.println("[" + nome + "] " + mensagem);
    }

    public String getNome() {
        return nome;
    }

    public List<String> getNotificacoes() {
        return List.copyOf(notificacoes);
    }
}
