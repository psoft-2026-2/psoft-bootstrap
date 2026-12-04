public class DisponibilidadeEvent {
    private String link;
    private Double frete;

    public DisponibilidadeEvent(String link, Double frete){
        this.link = link;
        this.frete = frete;
    }

    public String getLink(){
        return this.link;
    }

    public Double getFrete(){
        return this.frete;
    }
}