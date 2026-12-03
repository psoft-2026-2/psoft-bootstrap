public class ConsultarComposicaoComando  implements  Comando{
    private Sistema sistema; 
    private Produto item; 

    
    public ConsultarComposicaoComando(Sistema sistema, Produto item) {
        this.sistema = sistema;
        this.item = item;
    }


    @Override
    public void executar() {
        sistema.consultarComposicao(item);
    }
    
}
