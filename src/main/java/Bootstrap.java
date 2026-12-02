import java.math.BigDecimal;

public class Bootstrap {

    public static void main(String[] args) {

        System.out.println("Projeto de Software");

        Produto computador = new ProdutoIndividual("Computador", "Computador para escritório",
                new BigDecimal("2400.00"));
        Produto teclado = new ProdutoIndividual("Teclado", "Teclado USB", new BigDecimal("89.90"));
        Produto mouse = new ProdutoIndividual("Mouse", "Mouse USB", new BigDecimal("49.90"));

        Kit perifericos = new Kit("Kit de periféricos", "Teclado e mouse");
        perifericos.adicionar(teclado);
        perifericos.adicionar(mouse);

        Kit escritorio = new Kit("Kit de escritório", "Computador com periféricos");
        escritorio.adicionar(computador);
        escritorio.adicionar(perifericos);

        Catalogo catalogo = new Catalogo();
        catalogo.adicionar(computador);
        catalogo.adicionar(perifericos);
        catalogo.adicionar(escritorio);

        for (Produto produto : catalogo.consultarProdutos()) {
            System.out.printf("%s: R$ %s%n", produto.getNome(), catalogo.consultarPreco(produto));
        }
    }
}
