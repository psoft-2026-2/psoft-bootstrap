
package atividade7;

public class AgenteLogistica extends ProdutoAdapt {

    @Override
    public void produtoDisponivel(ProdutoEvento evento) {
        System.out.println(
            "Logística: produto disponível para entrega: "
            + evento.getProduto().getNome()
        );

        System.out.println("Link do produto: " + evento.getLink());
    }
}
