package catalogo;

public class Sistema {
    
    public static void main(String[] args) {
        
        ProdutoIndividual livro = new Livro("Clean Code", "Livro de boas práticas", 89.90);
        ProdutoIndividual notebook = new Computador("Notebook X", "Notebook 16GB RAM", 4500.00);
        ProdutoIndividual mouse = new Acessorio("Mouse sem fio", "Mouse ergonômico", 79.90);

        Kit kitEstudante = new Kit("Kit Estudante", "Notebook, livro e acessórios");
        kitEstudante.adicionarProduto(notebook);
        kitEstudante.adicionarProduto(livro);
        kitEstudante.adicionarProduto(mouse);

        System.out.println(kitEstudante.getPreco());

    }

}
