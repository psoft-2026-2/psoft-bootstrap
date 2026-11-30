public class Bootstrap {

    public static void main(String[] args) {

        System.out.println("Projeto de Software");

        ProdutoIndividual livro = new ProdutoIndividual("Clean Code", "Livro de boas praticas", 100.0);
        ProdutoIndividual notebook = new ProdutoIndividual("Notebook", "Notebook 16GB", 3000.0);
        ProdutoIndividual mouse = new ProdutoIndividual("Mouse", "Mouse sem fio", 50.0);

        KitProduto kitAcessorios = new KitProduto();
        kitAcessorios.adicionarItem(mouse);
        kitAcessorios.adicionarItem(livro);

        // Kit dentro de outro kit (composicao em varios niveis)
        KitProduto kitPromocional = new KitProduto();
        kitPromocional.adicionarItem(notebook);
        kitPromocional.adicionarItem(kitAcessorios);

        Gerencia gerencia = new Gerencia();
        gerencia.adicionarProduto(livro);
        gerencia.adicionarProduto(notebook);
        gerencia.addComposicao(kitPromocional);

        System.out.println("Preco do livro: " + gerencia.valorProduto(livro));               // 100.0
        System.out.println("Preco do kit acessorios: " + gerencia.valorKitPromocional(kitAcessorios)); // 150.0
        System.out.println("Preco do kit promocional: " + gerencia.valorKitPromocional(kitPromocional)); // 3150.0
        System.out.println("Itens no kit promocional: " + kitPromocional.listarKitProdutos().size());     // 2
        System.out.println("Valor total: " + gerencia.valorTotal());                          // 6250.0

        kitAcessorios.removerItem(livro);
        System.out.println("Kit promocional apos remover o livro: " + kitPromocional.getPreco()); // 3050.0
    }
}
