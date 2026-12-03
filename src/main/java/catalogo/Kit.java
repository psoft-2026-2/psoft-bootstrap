package catalogo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kit implements Produto {

    private final String nome;
    private final String descricao;
    private final List<Produto> itens = new ArrayList<>();

    public Kit(String nome, String descricao) {
        this.nome = Validacao.textoObrigatorio(nome, "nome");
        this.descricao = Validacao.textoObrigatorio(descricao, "descrição");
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
    public BigDecimal getPreco() {
        BigDecimal total = BigDecimal.ZERO;
        for (Produto item : itens) {
            total = total.add(item.getPreco());
        }
        return total;
    }

    public void adicionar(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto não pode ser nulo.");
        }
        if (produto == this || (produto instanceof Kit && ((Kit) produto).contem(this))) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo, direta ou indiretamente.");
        }
        itens.add(produto);
    }

    public boolean remover(Produto produto) {
        return itens.remove(produto);
    }

    public List<Produto> getComposicao() {
        return Collections.unmodifiableList(new ArrayList<>(itens));
    }

    private boolean contem(Produto procurado) {
        for (Produto item : itens) {
            if (item == procurado || (item instanceof Kit && ((Kit) item).contem(procurado))) {
                return true;
            }
        }
        return false;
    }
}
