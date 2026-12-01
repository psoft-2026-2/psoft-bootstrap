import java.util.*;

public class Kit implements ProdutoComposite {
    private String nome;
    private String descricao;
    private List<ProdutoComposite> produtos;

    public Kit(String nome, String descricao) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome nao pode ser nulo ou em branco");
        if (descricao == null || descricao.isBlank()) throw new IllegalArgumentException("Descricao nao pode ser nula ou em branco");

        this.nome = nome;
        this.descricao = descricao;
        this.produtos = new ArrayList<>();
    }

    public void adicionarProduto(ProdutoComposite p) {
        if (p == null) throw new IllegalArgumentException("Produto nao pode ser nulo");
        if (p == this || (p instanceof Kit kit && kit.contem(this))) {
            throw new IllegalArgumentException("Kit nao pode conter a si mesmo, direta ou indiretamente");
        }
        produtos.add(p);
    }

    public boolean removerProduto(ProdutoComposite p) {
        return produtos.remove(p);
    }

    public List<ProdutoComposite> consultarComponentes() {
        return new ArrayList<>(produtos);
    }

    private boolean contem(ProdutoComposite alvo) {
        for (ProdutoComposite p : produtos) {
            if (p == alvo || (p instanceof Kit kit && kit.contem(alvo))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public double consultarPreco() {
        double total = 0;
        for (ProdutoComposite p : produtos) {
            total += p.consultarPreco();
        }
        return total;
    }

    @Override
    public String exibirProduto() {
        StringBuilder sb = new StringBuilder();
        sb.append("Kit ").append(nome).append(" - ").append(descricao)
                .append(" | preco total: R$ ").append(String.format("%.2f", consultarPreco()));
        if (produtos.isEmpty()) {
            sb.append("\n  (vazio)");
        }
        for (ProdutoComposite p : produtos) {
            sb.append("\n  - ").append(p.exibirProduto().replace("\n", "\n    "));
        }
        return sb.toString();
    }
}
