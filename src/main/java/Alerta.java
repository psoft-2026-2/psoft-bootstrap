public class Alerta {
    
    private final String urlProduto;
    private final String codigoPromo;
    private final boolean disponivel;
    private final String categoria;

    public Alerta(String url, String codigoPromo, boolean disponivel, String categoria) {
        this.urlProduto = url;
        this.codigoPromo = codigoPromo;
        this.disponivel = disponivel;
        this.categoria = categoria;
    }

    public String getUrl() {
        return urlProduto;
    }

    public String getCodigo() {
        return codigoPromo;
    }

    public boolean getDisponibilidade() {
        return disponivel;
    }

    public String getCategoria() {
        return categoria;
    }

}
