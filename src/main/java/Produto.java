import java.util.ArrayList;
import java.util.List;

public class Produto {
    private List<Interessado> interessados;

    public Produto() {
        this.interessados = new ArrayList<>();
    }

    public void addInteressado(Interessado interessado) {
        interessados.add(interessado);
    }

    public void removeInteressado(int id) {
        interessados.remove(id);
    }

    public void notificaPromocao(ProdutoPromocaoEvent produtoPromocaoEvent) {
        for (Interessado interessado : interessados)
            interessado.recebeNotfPromocao(produtoPromocaoEvent);
    }

    public void notificaDisponibilidade(ProdutoDisponivelEvent produtoDisponivelEvent) {
        for (Interessado interessado : interessados)
            interessado.recebeNotfDisponibilidade(produtoDisponivelEvent);
    }
}
