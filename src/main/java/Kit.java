import java.util.ArrayList;
import java.util.List;

public class Kit implements Produto {

    private final String nome;
    private final String descricao;
    private final List<Produto> produtos;

    public Kit(String nome, String descricao) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        this.nome = nome;
        this.descricao = descricao;
        this.produtos = new ArrayList<>();
    }

    public void adicionaProduto(Produto p) {
        if (p == null) {
            throw new IllegalArgumentException("Produto não pode ser nulo");
        }
        if (p == this || (p instanceof Kit && ((Kit) p).contem(this))) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo (ciclo)");
        }
        this.produtos.add(p);
    }

    public void removeProduto(Produto p) {
        this.produtos.remove(p);
    }

    private boolean contem(Produto alvo) {
        for (Produto p : produtos) {
            if (p == alvo || (p instanceof Kit && ((Kit) p).contem(alvo))) {
                return true;
            }
        }
        return false;
    }

    public String consultaComposicao() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < produtos.size(); i++) {
            if (i > 0) {
                sb.append(" | ");
            }
            sb.append(produtos.get(i).getNome());
        }
        return sb.toString();
    }

    @Override
    public double getPreco() {
        double total = 0;
        for (Produto p : produtos) {
            total += p.getPreco();
        }
        return total;
    }

    @Override
    public String getNome() {
        return this.nome;
    }

    @Override
    public String getDescricao() {
        return this.descricao;
    }
}