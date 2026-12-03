package atvidade7;

public class AgenteLogistica  implements  Observador{

    @Override
    public void atualizar(EventoProduto e) {
     if (e.getTipoEvento() == TipoEvento.DISPONIVEL) {
            System.out.println("[Agente de Logística] Produto '" + e.getProduto().getNome()
                    + "' disponível. Calculando melhor entrega para a região: " + e.getRegiao());
        }
    }
    
}
