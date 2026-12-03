package catalogo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Catalogo {

    private final List<Produto> produtos = new ArrayList<>();

    public void adicionar(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto não pode ser nulo.");
        }
        if (produtos.contains(produto)) {
            throw new IllegalArgumentException("O produto já está no catálogo.");
        }
        produtos.add(produto);
    }

    public boolean remover(Produto produto) {
        return produtos.remove(produto);
    }

    public Optional<Produto> buscarPorNome(String nome) {
        if (nome == null) {
            return Optional.empty();
        }
        return produtos.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome.trim()))
                .findFirst();
    }

    public List<Produto> listar() {
        return Collections.unmodifiableList(new ArrayList<>(produtos));
    }
}
