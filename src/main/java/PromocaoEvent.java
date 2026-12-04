public class PromocaoEvent {
    private String link;
    private String cupom;

    public PromocaoEvent( String link, String cupom){
        this.link = link;
        this.cupom = cupom;
    }

    public String getLink(){
        return this.link;
    }

    public String getCupom(){
        return this.cupom;
    }
}
