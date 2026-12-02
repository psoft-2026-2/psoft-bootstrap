public class Bootstrap {

    public static void main(String[] args) {
        Produto livro = new Produto("Clean Code", "Livro de engenharia de software", 120.0);
        Produto notebook = new Produto("Notebook Pro", "Computador 16GB RAM", 4500.0);
        Produto mouse = new Produto("Mouse Sem Fio", "Acessorio ergonomico", 150.0);
        Produto teclado = new Produto("Teclado Mecanico", "Acessorio RGB", 300.0);

        ElementoKit itemIndividual = livro;
        System.out.println("=== Produto Individual ===");
        System.out.println(itemIndividual.consultaElementoKit());
        System.out.println("Preco: R$ " + itemIndividual.calculaPreco());

        Kit kitPerifericos = new Kit("Kit Perifericos", "Mouse e teclado promocionais");
        kitPerifericos.adicionaElemento(mouse);
        kitPerifericos.adicionaElemento(teclado);

        System.out.println("\n=== Kit Perifericos ===");
        System.out.println(kitPerifericos.consultaElementoKit());
        System.out.println("Preco total: R$ " + kitPerifericos.calculaPreco());

        Kit kitDev = new Kit("Kit Desenvolvedor", "Setup completo com livro e perifericos");
        kitDev.adicionaElemento(notebook);
        kitDev.adicionaElemento(kitPerifericos);
        livro.adicionaKit(kitDev);

        System.out.println("\n=== Kit Composto (Multinivel) ===");
        ElementoKit catalogoElemento = kitDev;
        System.out.println(catalogoElemento.consultaElementoKit());
        System.out.println("Preco total: R$ " + catalogoElemento.calculaPreco());

        kitPerifericos.removeElemento(mouse);
        System.out.println("\n=== Apos remover Mouse do Kit Perifericos ===");
        System.out.println(kitDev.consultaElementoKit());
        System.out.println("Novo preco total: R$ " + kitDev.calculaPreco());
    }
}
