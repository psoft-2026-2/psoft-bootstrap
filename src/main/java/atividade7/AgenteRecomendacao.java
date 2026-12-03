
package atividade7;

public class AgenteRecomendacao extends ProdutoAdapt {

    @Override
    public void produtoEmPromocao(ProdutoEvento evento) {
        System.out.println(
            "Recomendação: produto em promoção: "
            + evento.getProduto().getNome()
        );

        System.out.println(
            "Código promocional: " + evento.getCodigoPromocional()
        );
    }
}
