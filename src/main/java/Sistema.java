import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Sistema {
    private List<Produto> produtos = new ArrayList<>();
    private AgenteAdapter agenteAdapter;
    private List<Usuario> usuarios = new ArrayList<>();
    private List<List<Integer>> usuarioProdutosDesconto = new ArrayList<>();
    private List<List<Integer>> usuarioProdutosDisponivel = new ArrayList<>();

    public Sistema(AgenteAdapter adapter) {
        this.agenteAdapter = adapter;
    }

    public void addUsuario(Usuario u) {
        usuarios.add(u);
        usuarioProdutosDesconto.add(new ArrayList<>());
        usuarioProdutosDisponivel.add(new ArrayList<>());
    }

    public List<Usuario> listUsuario() {
        return new ArrayList<>(usuarios);
    }

    public boolean removeUsuario(int i) {
        if (i < 0 || i >= usuarios.size()) {
            return false;
        }
        usuarios.remove(i);
        usuarioProdutosDesconto.remove(i);
        usuarioProdutosDisponivel.remove(i);
        return true;
    }

    public void addProduto(Produto p) {
        produtos.add(p);
    }

    public List<Produto> listProduto() {
        return new ArrayList<>(produtos);
    }

    public boolean removeProduto(int i) {
        if (i < 0 || i >= produtos.size()) {
            return false;
        }
        produtos.remove(i);
        for (List<Integer> indices : usuarioProdutosDesconto) {
            indices.removeIf(x -> x == i);
            indices.replaceAll(x -> x > i ? x - 1 : x);
        }
        for (List<Integer> indices : usuarioProdutosDisponivel) {
            indices.removeIf(x -> x == i);
            indices.replaceAll(x -> x > i ? x - 1 : x);
        }
        return true;
    }

    public void addCupom(int indProduto, Cupom cupom) {
        Produto produto = produtos.get(indProduto);
        produto.setCupom(Objects.requireNonNull(cupom, "Cupom nao pode ser nulo"));
        notificaInscritos(new Evento(produto, "desconto"));
    }

    public void removeCupom(int indProduto) {
        produtos.get(indProduto).setCupom(null);
    }

    public void desconto(int indUser, int indProd) {
        if (indProd < 0 || indProd >= produtos.size()) {
            throw new IndexOutOfBoundsException("Produto inexistente: " + indProd);
        }
        if (!usuarioProdutosDesconto.get(indUser).contains(indProd)) {
            usuarioProdutosDesconto.get(indUser).add(indProd);
        }
    }

    public void disponivel(int indUser, int indProd) {
        if (indProd < 0 || indProd >= produtos.size()) {
            throw new IndexOutOfBoundsException("Produto inexistente: " + indProd);
        }
        if (!usuarioProdutosDisponivel.get(indUser).contains(indProd)) {
            usuarioProdutosDisponivel.get(indUser).add(indProd);
        }
    }

    public void notificaInscritos(Evento e) {
        if (e.getTipo().equals("desconto")) {
            notificaDesconto(e);
        } else if (e.getTipo().equals("disponivel")) {
            notificaDisponivel(e);
        }
    }

    private void notificaDesconto(Evento e) {
        agenteAdapter.notificaDesconto(e);
        int indProd = produtos.indexOf(e.getProduto());
        for (int i = 0; i < usuarioProdutosDesconto.size(); i++) {
            if (usuarioProdutosDesconto.get(i).contains(indProd)) {
                usuarios.get(i).notificaDesconto(e);
            }
        }
    }

    private void notificaDisponivel(Evento e) {
        agenteAdapter.notificaDisponibilidade(e);
        int indProd = produtos.indexOf(e.getProduto());
        for (int i = 0; i < usuarioProdutosDisponivel.size(); i++) {
            if (usuarioProdutosDisponivel.get(i).contains(indProd)) {
                usuarios.get(i).notificaDisponibilidade(e);
            }
        }
    }
}
