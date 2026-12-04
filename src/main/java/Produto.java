import java.util.ArrayList;
import java.util.List;


public class Produto {
    private final String nome;
    private final String categoria;
    private final String link;
    private final Loja loja;
    private boolean disponivel;
    private String codigoPromocional;

    private final List<ObservadorDisponibilidade> observadoresDisponibilidade = new ArrayList<>();
    private final List<ObservadorPromocao> observadoresPromocao = new ArrayList<>();

    public Produto(String nome, String categoria, String link, Loja loja) {
        if (nome == null || link == null || loja == null)
            throw new IllegalArgumentException("Nome, link e loja são obrigatórios");
        this.nome = nome;
        this.categoria = categoria;
        this.link = link;
        this.loja = loja;
        this.disponivel = false;
    }

    // ===== Inscrição de observadores =====

    public void inscreverDisponibilidade(ObservadorDisponibilidade o) {
        if (o == null) throw new IllegalArgumentException("Observador não pode ser nulo");
        if (!observadoresDisponibilidade.contains(o)) observadoresDisponibilidade.add(o);
    }

    public void removerDisponibilidade(ObservadorDisponibilidade o) {
        observadoresDisponibilidade.remove(o);
    }

    public void inscreverPromocao(ObservadorPromocao o) {
        if (o == null) throw new IllegalArgumentException("Observador não pode ser nulo");
        if (!observadoresPromocao.contains(o)) observadoresPromocao.add(o);
    }

    public void removerPromocao(ObservadorPromocao o) {
        observadoresPromocao.remove(o);
    }

    // ===== Alterações monitoradas =====

    /** Notifica apenas quando o produto PASSA a estar disponível (alteração relevante). */
    public void setDisponivel(boolean disponivel) {
        boolean passouAEstarDisponivel = !this.disponivel && disponivel;
        this.disponivel = disponivel;
        if (passouAEstarDisponivel) {
            notificarDisponibilidade();
        }
    }

    /** Coloca o produto em promoção com o código fornecido pela loja e notifica os interessados. */
    public void entrarEmPromocao(String codigoPromocional) {
        if (codigoPromocional == null || codigoPromocional.isBlank())
            throw new IllegalArgumentException("Código promocional é obrigatório");
        this.codigoPromocional = codigoPromocional;
        notificarPromocao();
    }

    public void encerrarPromocao() {
        this.codigoPromocional = null;
    }

    private void notificarDisponibilidade() {
        for (ObservadorDisponibilidade o : List.copyOf(observadoresDisponibilidade)) {
            o.produtoDisponivel(this);
        }
    }

    private void notificarPromocao() {
        for (ObservadorPromocao o : List.copyOf(observadoresPromocao)) {
            o.produtoEmPromocao(this);
        }
    }

    // ===== Getters (modelo pull: o observador busca o que precisa) =====

    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }
    public String getLink() { return link; }
    public Loja getLoja() { return loja; }
    public boolean isDisponivel() { return disponivel; }
    public boolean isEmPromocao() { return codigoPromocional != null; }
    public String getCodigoPromocional() { return codigoPromocional; }
}
