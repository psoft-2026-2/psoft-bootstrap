public class Terminal {
    private  Comando comando; 

    public void  configurarComando(Comando comando){
        this.comando = comando; 
    }

    public void executarComando(){
        if (comando != null) {
            comando.executar();
            
        }
    }
}
