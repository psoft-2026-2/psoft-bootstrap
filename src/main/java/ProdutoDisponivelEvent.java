public class ProdutoDisponivelEvent {
    private String link;

    public ProdutoDisponivelEvent(String link) {
        this.link = link;
    }

    public String getLink() {
        return  this.link;
    }
}
