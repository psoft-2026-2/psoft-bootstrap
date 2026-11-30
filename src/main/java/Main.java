public class Main {

    public static void main(String[] args) {

        Sistema sistema = new Sistema();

        Produto livro = new ProdutoIndividual("Livro", "Livro de Engenharia de Software", 150.0);
        Produto notebook = new ProdutoIndividual("Notebook", "Notebook 16 GB RAM", 4000.0);
        Produto mouse = new ProdutoIndividual("Mouse", "Mouse sem fio", 100.0);

        ProdutoComp kitAcessorios = new ProdutoComp("Kit Acessórios", "Notebook com mouse");
        sistema.adicionarAoKit(kitAcessorios, notebook);
        sistema.adicionarAoKit(kitAcessorios, mouse);

        ProdutoComp kitPromocional = new ProdutoComp("Kit Promocional", "Livro e kit de acessórios");
        sistema.adicionarAoKit(kitPromocional, livro);
        sistema.adicionarAoKit(kitPromocional, kitAcessorios);

        sistema.adicionarAoCatalogo(kitPromocional);

        System.out.println(kitPromocional.getNome() + ": R$ " + sistema.consultarPreco(kitPromocional));
    }
}
