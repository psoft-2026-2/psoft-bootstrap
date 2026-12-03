
package atividade7;

public class Usuario extends ProdutoAdapt {

    @Override
    public void produtoDisponivel(ProdutoEvento evento) {
        System.out.println(
            "Produto disponível: " + evento.getProduto().getNome()
        );

        System.out.println("Link: " + evento.getLink());
    }

    @Override
    public void produtoEmPromocao(ProdutoEvento evento) {
        System.out.println(
            "Produto em promoção: " + evento.getProduto().getNome()
        );

        System.out.println(
            "Código promocional: " + evento.getCodigoPromocional()
        );
    }
}
