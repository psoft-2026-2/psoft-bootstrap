public class Logistica implements Watcher {

    public void findBestOption(Produto produto) {
        System.out.println("Calculando melhor opcao de entrega...");
        System.out.println("Melhor entrega encontrada para: "
                + produto.getNome());
    }

    @Override
    public void update(Produto produto, String evento) {

        if (evento.equals("DISPONIVEL")) {
            System.out.println("\n[LOGISTICA]");
            findBestOption(produto);
        }
    }
}