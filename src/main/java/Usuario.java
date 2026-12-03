public class Usuario implements ProdutoListener {
    
    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    @Override
    public void produtoDisponivel(Alerta alerta) {
        System.out.println("Notificação para " + this.nome + ":");
        System.out.println("-> Produto está disponível!");
        System.out.println("Link: " + alerta.getUrl());
        System.out.println();
    }

    @Override
    public void produtoEmPromocao(Alerta alerta) {
        System.out.println("Notificação para " + this.nome + ":");
        System.out.println("-> Produto em PROMOÇÃO!");
        System.out.println("Link: " + alerta.getUrl() + " | " + "Código: " + alerta.getCodigo());
        System.out.println();
    }

}
