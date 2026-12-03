package catalogo;

import java.math.BigDecimal;

public class Livro extends ProdutoIndividual {

    private final String autor;

    public Livro(String nome, String descricao, BigDecimal preco, String autor) {
        super(nome, descricao, preco);
        this.autor = Validacao.textoObrigatorio(autor, "autor");
    }

    public String getAutor() {
        return autor;
    }
}
