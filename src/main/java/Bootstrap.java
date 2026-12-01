public class Bootstrap {

    public static void main(String[] args) {

        Produto livro = new Produto("Livro", "Livro de Java", 100.0);
        Produto computador = new Produto("Computador", "Notebook", 3000.0);
        Produto mouse = new Produto("Mouse", "Mouse sem fio", 80.0);
        Produto teclado = new Produto("Teclado", "Teclado mecânico", 200.0);

        KitPromocional kitAcessorios = new KitPromocional("Kit Acessórios");
        kitAcessorios.addElemento(mouse);
        kitAcessorios.addElemento(teclado);

        KitPromocional kitCombo = new KitPromocional("Kit Combo");
        kitCombo.addElemento(livro);
        kitCombo.addElemento(computador);
        kitCombo.addElemento(kitAcessorios);

        LojaVirtual loja = new LojaVirtual("Loja Virtual", "https://loja.exemplo.com");
        loja.addElemento(livro);
        loja.addElemento(computador);
        loja.addElemento(kitAcessorios);
        loja.addElemento(kitCombo);

        System.out.println("Loja: " + loja.getNome() + " (" + loja.getUrl() + ")");
        System.out.println("Produtos: " + loja.getNomesProdutos());
        System.out.println("Preço do Livro: R$ " + livro.getPreco());
        System.out.println("Preço do Kit Acessórios: R$ " + kitAcessorios.getPreco());
        System.out.println("Preço do Kit Combo: R$ " + kitCombo.getPreco());
        System.out.println("Composição do Kit Combo: " + kitCombo.getNomeProdutos());

        Produto webcam = new Produto("Webcam", "Webcam HD", 150.0);
        loja.addNoKit(kitCombo, webcam);
        System.out.println("Após adicionar Webcam, Kit Combo: R$ " + kitCombo.getPreco());

        kitCombo.removeElemento(webcam);
        System.out.println("Após remover Webcam, Kit Combo: R$ " + kitCombo.getPreco());
    }
}
