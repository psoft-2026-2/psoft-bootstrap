public class Usuario implements ObserverDisp, ObserverPromo {
    
    private String name;
    private String email;

    public Usuario(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public void onPromocao(Produto p) {
        System.out.println(this.name + ", o produto " + p.getName() + " está disponível!" +
        "\nLink do produto: " + p.getLink());
    }

    @Override
    public void onDisponivel(Produto p) {
        System.out.println(this.name + ", o produto " + p.getName() + " entrou em promoção!" +
        "\nLink do produto: " + p.getLink() +
        "\nCupom: " + p.getCodigoPromo());
    }

    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }
}
