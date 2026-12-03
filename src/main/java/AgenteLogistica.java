public class AgenteLogistica extends InterresadoAdapter {
    @Override
    public void produtoDisponivel(InformacoesEvento evento) {
        calcularMelhorEntrega(evento.getProduto());
    }

    private void calcularMelhorEntrega(Produto produto) {
        System.out.printf("Logística: opções simuladas para %s: Nordeste — entrega expressa; "
                + "Sudeste — retirada em loja.%n", produto.getNome());
    }
}
