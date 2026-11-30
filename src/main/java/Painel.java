public class Painel {

    public void consulta(Consulta c) {
        System.out.println("Preço: R$ " + c.preco());
        System.out.println("Composição:");
        for (Produto p : c.composicao()) {
            System.out.println("  - " + p.getNome() + " (" + p.getTipo().tipoProduto() + ") R$ " + p.getPreco());
        }
    }
}
