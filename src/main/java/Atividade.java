public class Atividade {

    public static void main(String[] args) {
        Produto livro = new Produto("Design Patterns", "Padrões de projeto (GoF)", 120.0, new Livros());
        Produto notebook = new Produto("Notebook", "Notebook 16GB RAM", 4500.0, new Computador());
        Produto mouse = new Produto("Mouse", "Mouse sem fio", 80.0, new Acessorio());

        Kit kitEstudo = new Kit();
        kitEstudo.addProduto(livro);
        kitEstudo.addProduto(mouse);

        Kit kitCompleto = new Kit();
        kitCompleto.addProduto(notebook);
        kitCompleto.addKit(kitEstudo);

        Painel painel = new Painel();

        // O mesmo tipo de consulta trata produto e kit de forma uniforme (Composite)
        System.out.println("== Produto individual");
        painel.consulta(new ConsultaPreco(livro));

        System.out.println("\n== Kit completo (contém outro kit)");
        painel.consulta(new ConsultaPreco(kitCompleto));

        kitEstudo.removeProduto(mouse);
        System.out.println("\n== Kit completo após remover o mouse");
        painel.consulta(new ConsultaPreco(kitCompleto));

        // As consultas do UML original continuam funcionando
        System.out.println("\n== ConsultaPrecoKit");
        painel.consulta(new ConsultaPrecoKit(kitCompleto));
    }
}
