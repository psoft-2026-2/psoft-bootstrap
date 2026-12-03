public class Bootstrap {

    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        Terminal terminal = new Terminal();

        // Criando produtos individuais (Folhas)
        Produto livro = new Livro("Clean Code", "Livro de Engenharia de Software", 120.0);
        Produto notebook = new Computador("Notebook Dev", "16GB RAM, SSD 512GB", 4500.0);
        Produto mouse = new Acessorio("Mouse Sem Fio", "Ergonômico", 150.0);
        Produto teclado = new Acessorio("Teclado Mecânico", "Switch Brown", 350.0);

        // Criando Kit nível 1 (Periféricos)
        Kit kitPerifericos = new Kit("Kit Periféricos", "Mouse + Teclado");
        kitPerifericos.adicionarProduto(mouse);
        kitPerifericos.adicionarProduto(teclado);

        // Criando Kit nível 2 (Kit dentro de Kit - Home Office Completo)
        Kit kitHomeOffice = new Kit("Kit Home Office", "Setup completo para programadores");
        kitHomeOffice.adicionarProduto(notebook);
        kitHomeOffice.adicionarProduto(livro);
        kitHomeOffice.adicionarProduto(kitPerifericos);

        // Executando ações via Terminal (Command)
        terminal.configurarComando(new AdicionarComando(sistema, kitHomeOffice));
        terminal.executarComando();

        terminal.configurarComando(new ConsultarPrecoComando(sistema, kitHomeOffice));
        terminal.executarComando();

        terminal.configurarComando(new ConsultarComposicaoComando(sistema, kitHomeOffice));
        terminal.executarComando();
    }
}
