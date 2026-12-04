import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class AgentRecomenda extends ProdutoAdapter {
    private final Map<String, List<Produto>> recomendados = new HashMap<>();

    @Override
    public void notificarPromocao(ProdutoEvent event) {
        Objects.requireNonNull(event, "Evento nao pode ser nulo");
        Produto produto = event.getProduto();
        String categoria = produto.getCategoria();
        if (categoria == null || categoria.isBlank()) {
            System.out.println("AgentRecomenda: promocao recebida, mas o produto "
                    + produto.getNome() + " nao possui categoria; recomendacoes nao atualizadas");
            return;
        }
        AtualizaRecomendados(produto, categoria);
        System.out.println("AgentRecomenda: recomendacoes atualizadas para a categoria "
                + categoria + " com o produto " + produto.getNome());
    }

    public void AtualizaRecomendados(Produto produto, String categoria) {
        Objects.requireNonNull(produto, "Produto nao pode ser nulo");
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Categoria nao pode ser nula ou vazia");
        }
        List<Produto> produtos = recomendados.computeIfAbsent(categoria, chave -> new ArrayList<>());
        if (!produtos.contains(produto)) {
            produtos.add(produto);
        }
    }

    public List<Produto> listarRecomendados(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Categoria nao pode ser nula ou vazia");
        }
        List<Produto> produtos = recomendados.get(categoria);
        if (produtos == null) {
            return List.of();
        }
        return Collections.unmodifiableList(produtos);
    }

    public boolean removerRecomendado(Produto produto, String categoria) {
        Objects.requireNonNull(produto, "Produto nao pode ser nulo");
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Categoria nao pode ser nula ou vazia");
        }
        List<Produto> produtos = recomendados.get(categoria);
        if (produtos == null) {
            return false;
        }
        boolean removido = produtos.remove(produto);
        if (produtos.isEmpty()) {
            recomendados.remove(categoria);
        }
        return removido;
    }
}
