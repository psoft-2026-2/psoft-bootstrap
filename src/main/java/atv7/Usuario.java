package atv7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Usuário do site: cria alertas e recebe notificações dos produtos que acompanha. */
public class Usuario implements ProdutoListener {

    private final String nome;
    private final String email;
    private final List<ProdutoSource> alertas = new ArrayList<>();
    private final List<String> notificacoes = new ArrayList<>();

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public void criarAlerta(ProdutoSource produto) {
        if (!alertas.contains(produto)) {
            alertas.add(produto);
            produto.addProdutoListener(this);
        }
    }

    public void removerAlerta(ProdutoSource produto) {
        alertas.remove(produto);
        produto.removeProdutoListener(this);
    }

    @Override
    public void produtoDisponivel(ProdutoEvent evento) {
        registrar(evento.getProduto().getNome() + " está disponível! Acesse: "
                + evento.getLinkAcesso());
    }

    @Override
    public void produtoEmPromocao(ProdutoEvent evento) {
        registrar(evento.getProduto().getNome() + " entrou em promoção! Acesse: "
                + evento.getLinkAcesso() + " | Código: "
                + evento.getCodigoPromocional().orElse("-"));
    }

    private void registrar(String mensagem) {
        notificacoes.add(mensagem);
        System.out.println("[Notificação para " + nome + "] " + mensagem);
    }

    public String getNome() { return nome; }

    public String getEmail() { return email; }

    public List<ProdutoSource> getAlertas() { return Collections.unmodifiableList(alertas); }

    public List<String> getNotificacoes() { return Collections.unmodifiableList(notificacoes); }
}
