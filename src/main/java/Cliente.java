public class Cliente {

    public static void main(String[] args) {
        Produto livro = new Produto("Livro Java", "Programação em Java", 120.0);
        Produto notebook = new Produto("Notebook", "Notebook 16GB RAM", 4500.0);
        Produto mouse = new Produto("Mouse", "Mouse sem fio", 80.0);
        Produto teclado = new Produto("Teclado", "Teclado mecânico", 250.0);

        Kit acessorios = new Kit("Kit Acessórios");
        acessorios.add(mouse);
        acessorios.add(teclado);

        Kit promocional = new Kit("Kit Promocional");
        promocional.add(notebook);
        promocional.add(acessorios); // kit dentro de kit

        exibir(livro);
        exibir(acessorios);
        exibir(promocional);

        System.out.println("\nComposição de " + promocional.getNome() + ":");
        for (Catalogo item : promocional.getProdutos()) {
            System.out.println(" - " + item.getNome());
        }

        promocional.remove(acessorios);
        System.out.println("\nApós remover " + acessorios.getNome() + ":");
        exibir(promocional);
    }

    private static void exibir(Catalogo c) {
        System.out.printf("%s -> R$ %.2f%n", c.getNome(), c.getValorTotal());
    }
}
