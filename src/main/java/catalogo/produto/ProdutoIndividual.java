package catalogo.produto;
import catalogo.Componente;

import java.util.Objects;

public abstract class ProdutoIndividual implements Componente {
    private final String nome;
    private final String descricao;
    private final double preco;

    protected ProdutoIndividual(String nome, String descricao, double preco) {
        this.nome = Objects.requireNonNull(nome, "nome não pode ser nulo");
        this.descricao = Objects.requireNonNull(descricao, "descrição não pode ser nula");
        if (preco < 0) {
            throw new IllegalArgumentException("preço não pode ser negativo");
        }
        this.preco = preco;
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
    public double getPreco() {
        return preco;
    }
}
