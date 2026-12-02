public class Main {

    public static void main(String[] args) {
        // Produtos individuais
        ComponenteCatalogo livro = new Livro("Design Patterns", "Livro da GoF", 120.00);
        ComponenteCatalogo notebook = new Computador("Notebook X", "16GB RAM, 512GB SSD", 4500.00);
        ComponenteCatalogo mouse = new Acessorio("Mouse sem fio", "Mouse ergonômico", 80.00);
        ComponenteCatalogo teclado = new Acessorio("Teclado mecânico", "Switch azul", 250.00);

        // Kit simples
        Kit kitPeriferico = new Kit("Kit Periféricos", "Mouse + teclado");
        kitPeriferico.adicionar(mouse);
        kitPeriferico.adicionar(teclado);

        // Kit dentro de kit (vários níveis)
        Kit kitDev = new Kit("Kit Desenvolvedor", "Notebook, periféricos e livro");
        kitDev.adicionar(notebook);
        kitDev.adicionar(kitPeriferico);
        kitDev.adicionar(livro);

        // O cliente trata tudo pela mesma interface
        System.out.println("=== Consulta de preços ===");
        imprimirPreco(livro);
        imprimirPreco(kitPeriferico);
        imprimirPreco(kitDev);

        System.out.println("\n=== Composição do kit ===");
        kitDev.exibirComposicao("");

        // Remoção
        kitDev.remover(livro);
        System.out.println("\n=== Após remover o livro ===");
        kitDev.exibirComposicao("");

        // Verificações
        System.out.println("\n=== Verificações ===");
        verificar("Preço do produto individual", livro.getPreco() == 120.00);
        verificar("Preço do kit simples", kitPeriferico.getPreco() == 330.00);
        verificar("Preço do kit aninhado após remoção", kitDev.getPreco() == 4830.00);

        // Novo tipo de produto sem alterar Kit nem o cliente
        ComponenteCatalogo jogo = new ProdutoIndividual("Jogo", "Jogo de tabuleiro", 200.00);
        kitDev.adicionar(jogo);
        verificar("Novo tipo de produto no kit", kitDev.getPreco() == 5030.00);
    }

    private static void imprimirPreco(ComponenteCatalogo c) {
        System.out.println(c.getNome() + ": R$ " + String.format("%.2f", c.getPreco()));
    }

    private static void verificar(String descricao, boolean ok) {
        System.out.println((ok ? "[OK] " : "[FALHOU] ") + descricao);
    }
}