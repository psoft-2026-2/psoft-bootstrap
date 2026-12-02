import java.math.BigDecimal;
import java.util.List;

public class CompositeTest {

    public static void main(String[] args) {
        recalculaPrecoAposRemoverItemDoSubkit();
        rejeitaCicloIndiretoSemAlterarComposicao();
    }

    private static void recalculaPrecoAposRemoverItemDoSubkit() {
        Produto livro = new ProdutoIndividual("Livro", "Livro de Java", new BigDecimal("40.10"));
        Produto mouse = new ProdutoIndividual("Mouse", "Mouse USB", new BigDecimal("59.90"));
        Kit perifericos = new Kit("Periféricos", "Acessórios");
        perifericos.adicionar(mouse);
        Kit oferta = new Kit("Oferta", "Livro com acessórios");
        oferta.adicionar(livro);
        oferta.adicionar(perifericos);
        Catalogo catalogo = new Catalogo();

        assert catalogo.consultarPreco(oferta).compareTo(new BigDecimal("100.00")) == 0;
        assert oferta.consultarComposicao().equals(List.of(livro, perifericos));

        boolean removeu = perifericos.remover(mouse);

        assert removeu;
        assert perifericos.consultarComposicao().isEmpty();
        assert catalogo.consultarPreco(oferta).compareTo(new BigDecimal("40.10")) == 0;
    }

    private static void rejeitaCicloIndiretoSemAlterarComposicao() {
        Kit primeiro = new Kit("Primeiro", "Kit principal");
        Kit segundo = new Kit("Segundo", "Subkit");
        primeiro.adicionar(segundo);

        try {
            segundo.adicionar(primeiro);
            throw new AssertionError("O kit aceitou uma composição circular.");
        } catch (IllegalArgumentException esperado) {
            assert segundo.consultarComposicao().isEmpty();
        }
    }
}
