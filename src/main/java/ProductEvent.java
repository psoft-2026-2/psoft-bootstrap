public class ProductEvent {

    private final String link;
    private final String codPromo;
    private final boolean disponivel;
    private final String categoria;

    public ProductEvent(String link, String codPromo,
                        boolean disponivel, String categoria) {

        this.link = link;
        this.codPromo = codPromo;
        this.disponivel = disponivel;
        this.categoria = categoria;
    }

    public String getLink() {
        return link;
    }

    public String getCod() {
        return codPromo;
    }

    public boolean getDisponibilidade() {
        return disponivel;
    }

    public String getCategoria() {
        return categoria;
    }
}
