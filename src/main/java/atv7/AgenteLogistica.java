package atv7;

public class AgenteLogistica implements Observer {

    @Override
    public void atualizar(EventoProduto evento) {
        if (evento.getTipo() == TipoEvento.DISPONIBILIDADE) {
            calcularMelhorEntrega(evento.getProduto());
        }
    }

    public void calcularMelhorEntrega(Produto p) {
        System.out.println("[Logistica] Calculando melhor opcao de entrega por regiao para: " + p.getNome());
    }
}
