public class RemoverComando implements  Comando{
    private  Sistema sistema; 
    private  Produto item; 

    


    public RemoverComando(Sistema sistema, Produto item) {
        this.sistema = sistema;
        this.item = item;
    }
    
    @Override
    public void executar() {
       this.sistema.remover(item);

    }
    
}
