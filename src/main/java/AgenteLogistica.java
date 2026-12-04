public class AgenteLogistica {

    private void calculaLogistica(Produto p) {
        System.out.println("Logistica: calculando melhor entrega de " + p.getNome());
    }

    public void notificaDisponibilidade(Evento e) {
        calculaLogistica(e.getProduto());
    }
}
