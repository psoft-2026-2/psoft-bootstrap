public class Usuario implements ProductObserver {

    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    @Override
    public void entrouPromo(ProductEvent p) {
        System.out.println("Notificação para " + nome);
        System.out.println("Produto entrou em promoção!");
        System.out.println("Link: " + p.getLink());
        System.out.println("Código: " + p.getCod());
        System.out.println();
    }

    @Override
    public void disponivel(ProductEvent p) {
        System.out.println("Notificação para " + nome);
        System.out.println("Produto disponível!");
        System.out.println("Link: " + p.getLink());
        System.out.println();
    }
}
