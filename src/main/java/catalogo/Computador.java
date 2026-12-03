package catalogo;

import java.math.BigDecimal;

public class Computador extends ProdutoIndividual {

    private final String marca;

    public Computador(String nome, String descricao, BigDecimal preco, String marca) {
        super(nome, descricao, preco);
        this.marca = Validacao.textoObrigatorio(marca, "marca");
    }

    public String getMarca() {
        return marca;
    }
}
