package atvidade7;

public class EventoProduto {
    private Produto produto; 
    private TipoEvento tipoEvento; 
    private double frente; 
    private String regiao; 
    private String codigoPromocional;
   
    public EventoProduto(Produto produto, TipoEvento tipoEvento, double frente, String regiao,
            String codigoPromocional) {
        this.produto = produto;
        this.tipoEvento = tipoEvento;
        this.frente = frente;
        this.regiao = regiao;
        this.codigoPromocional = codigoPromocional;
    }

    public Produto getProduto() {
        return produto;
    }

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public double getFrente() {
        return frente;
    }

    public String getRegiao() {
        return regiao;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    } 
    public void modificarTipoEvento(TipoEvento novoTipo){
        this.tipoEvento = novoTipo; 
    }
    

    

}
