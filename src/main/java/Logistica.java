public class Logistica implements ProdutoObserver {

    @Override
    public void atualizar(ProdutoEvento evento) {

        if (evento.getTipo() == TipoEvento.DISPONIVEL) {

            calcularEntrega(evento.getProduto());

        }
    }

    public void calcularEntrega(Produto produto) {

        System.out.println(
            "Logística: calculando entrega do produto "
            + produto.getNome()
        );

        System.out.println("Frete: R$ " + produto.getFrete());

        // Aqui entraria o cálculo para diferentes regiões.
    }
}
