import java.time.LocalDateTime;

public class Alteracao {
    private LocalDateTime dataHora;
    private String idProduto;
    private String link;
    private String codigoPromo;

    public Alteracao(LocalDateTime dataHora, String idProduto) {
        this(dataHora, idProduto, null, null);
    }

    public Alteracao(LocalDateTime dataHora, String idProduto, String link, String codigoPromo) {
        this.dataHora = dataHora;
        this.idProduto = idProduto;
        this.link = link;
        this.codigoPromo = codigoPromo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(String idProduto) {
        this.idProduto = idProduto;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getCodigoPromo() {
        return codigoPromo;
    }

    public void setCodigoPromo(String codigoPromo) {
        this.codigoPromo = codigoPromo;
    }
}
