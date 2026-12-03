public class Usuario implements Watcher {

    private String nome;
    private String telefone;

    public Usuario(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public void acompanharProduto(Produto produto) {
        produto.adicionarWatcher(this);
    }

    @Override
    public void update(Produto produto, String evento) {

        if (evento.equals("DISPONIVEL")) {
            System.out.println("\n[USUARIO]");
            System.out.println(nome + " recebeu uma notificacao!");
            System.out.println("Produto disponivel: " + produto.getNome());
            System.out.println("Link de acesso ao produto.");
        }

        if (evento.equals("PROMOCAO")) {
            System.out.println("\n[USUARIO]");
            System.out.println(nome + " recebeu uma promocao!");
            System.out.println("Produto: " + produto.getNome());
            System.out.println("Codigo promocional: "
                    + produto.getPromocao());
        }
    }
}