import java.util.ArrayList;
import java.util.List;

//Source (Subject) do Observer
public class Loja {

    private List<ProdutoListener> interessados = new ArrayList<>();

    public void addInteressado(ProdutoListener i) {
        if (i != null && !interessados.contains(i)) {
            interessados.add(i);
        }
    }

    public void removeInteressado(ProdutoListener i) {
        interessados.remove(i);
    }

    public void prodDisponivel(Produto p) {
        System.out.println(">> Loja: " + p.getNome() + " passou a estar disponível");
        notificaProdDisponivel(p);
    }

    public void prodEmPromocao(Produto p) {
        System.out.println(">> Loja: " + p.getNome() + " entrou em promoção");
        notificaProdEmPromocao(p);
    }

    private void notificaProdDisponivel(Produto p) {
        for (ProdutoListener i : new ArrayList<>(interessados)) {
            i.prodDisponivel(p);
        }
    }

    private void notificaProdEmPromocao(Produto p) {
        for (ProdutoListener i : new ArrayList<>(interessados)) {
            i.prodEmPromocao(p);
        }
    }
}
