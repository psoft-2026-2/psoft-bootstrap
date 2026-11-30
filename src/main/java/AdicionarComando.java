public class AdicionarComando implements  Comando {
        private Sistema sistema; 
        private Produto item; 
        
        
        
        public AdicionarComando(Sistema sistema, Produto item) {
            this.sistema = sistema;
            this.item = item;
        }



        @Override
        public void executar() {
            sistema.adicionar(item);
        }

    
}
