package catalogo;

import java.math.BigDecimal;

public abstract class ProdutoIndividual implements Produto {

    private final String nome;
    private final String descricao;
    private final BigDecimal preco;

    protected ProdutoIndividual(String nome, String descricao, BigDecimal preco) {
        this.nome = Validacao.textoObrigatorio(nome, "nome");
        this.descricao = Validacao.textoObrigatorio(descricao, "descrição");
        if (preco == null || preco.signum() < 0) {
            throw new IllegalArgumentException("O preço deve ser informado e não pode ser negativo.");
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
    public BigDecimal getPreco() {
        return preco;
    }
}
