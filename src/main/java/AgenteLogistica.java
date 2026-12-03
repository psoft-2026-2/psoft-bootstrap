public class AgenteLogistica extends ProdutoAdapter {

    @Override
    public void produtoDisponivel(ProdutoEvent e) {
        System.out.println(
            "[Logística] Produto disponível: "
            + e.getSource().getNome()
        );

        System.out.println(
            "Calculando a melhor opção de entrega "
            + "para diferentes regiões."
        );
    }
}
