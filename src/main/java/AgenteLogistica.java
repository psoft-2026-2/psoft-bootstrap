public class AgenteLogistica extends ProdutoAdapter {
    @Override
    public void produtoDisponivel(ProdutoEvent e) {
        calcularMelhorEntrega();
    }

    private void calcularMelhorEntrega() {
        System.out.println("Calculando melhor entrega.");
    }
}
