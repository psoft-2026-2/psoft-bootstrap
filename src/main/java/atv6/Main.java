package atv6;

public class Main {

    public static void main(String[] args) {
        CatalogoDeProdutos catalogo = new CatalogoDeProdutos();

        Produto livro = catalogo.criarProduto("Livro Java", "Livro de programação", 80.0);
        Produto notebook = catalogo.criarProduto("Notebook", "Notebook 16GB", 3500.0);
        Produto mouse = catalogo.criarProduto("Mouse", "Mouse sem fio", 70.0);
        Produto mochila = catalogo.criarProduto("Mochila", "Mochila para notebook", 150.0);

        Kit acessorios = catalogo.criarKit("Acessórios", "Mouse + mochila");
        catalogo.adicionarAoKit(acessorios.getId(), mouse.getId());
        catalogo.adicionarAoKit(acessorios.getId(), mochila.getId());

        Kit estudante = catalogo.criarKit("Kit Estudante", "Notebook + livro + acessórios");
        catalogo.adicionarAoKit(estudante.getId(), notebook.getId());
        catalogo.adicionarAoKit(estudante.getId(), livro.getId());
        catalogo.adicionarAoKit(estudante.getId(), acessorios.getId()); // kit dentro de kit

        System.out.println("Preço do livro: " + catalogo.consultarPreco(livro.getId()));
        System.out.println("Preço do kit estudante: " + catalogo.consultarPreco(estudante.getId()));
        imprimir(estudante, "");

        catalogo.editarPreco(mouse.getId(), 100.0);
        System.out.println("Após mudar preço do mouse: " + estudante.getPreco());

        catalogo.removerDoKit(estudante.getId(), livro.getId());
        System.out.println("Após remover o livro: " + estudante.getPreco());
    }

    private static void imprimir(ItemCatalogo item, String indent) {
        System.out.println(indent + item);
        if (item instanceof Kit kit) {
            for (ItemCatalogo filho : kit.consultarComposicao()) {
                imprimir(filho, indent + "  ");
            }
        }
    }
}
