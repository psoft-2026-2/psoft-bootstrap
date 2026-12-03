import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Sistema {
    private final Produto produto;
    private final List<Interresado> interresados;

    public Sistema(Produto produto) {
        this.produto = Objects.requireNonNull(produto);
        this.interresados = new ArrayList<>();
    }

    public void adicionarInterresado(Interresado interresado) {
        Objects.requireNonNull(interresado);
        if (!interresados.contains(interresado)) {
            interresados.add(interresado);
        }
    }

    public void removerInterresado(Interresado interresado) {
        interresados.remove(interresado);
    }

    public void produtoDisponivel() {
        if (!produto.isDisponivel()) {
            produto.setDisponivel(true);
            acionarInterresadosProdutoDisponivel();
        }
    }

    public void produtoPromocao() {
        acionarInterresadosProdutoPromocao();
    }

    private void acionarInterresadosProdutoDisponivel() {
        InformacoesEvento evento = new InformacoesEvento(produto);
        for (Interresado interresado : interresados) {
            interresado.produtoDisponivel(evento);
        }
    }

    private void acionarInterresadosProdutoPromocao() {
        InformacoesEvento evento = new InformacoesEvento(produto);
        for (Interresado interresado : interresados) {
            interresado.produtoEmPromocao(evento);
        }
    }
}
