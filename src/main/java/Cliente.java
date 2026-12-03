
import java.util.ArrayList;
import java.util.List;

public class Cliente implements ProdutoObserver {

    private String nome;
    private List<Produto> interesses;

    public Cliente(String nome) {
        this.nome = nome;
        this.interesses = new ArrayList<>();
    }

    public void adicionarInteresse(Produto produto) {

        if (!interesses.contains(produto)) {
            interesses.add(produto);
            produto.adicionarObservador(this);
        }
    }

    @Override
    public void atualizar(ProdutoEvento evento) {

        if (evento.getTipo() == TipoEvento.DISPONIVEL) {

            System.out.println(
                nome + " recebeu uma notificação: "
                + evento.getProduto().getNome()
                + " está disponível!"
            );

            System.out.println("Link: " + evento.getLink());
        }

        else if (evento.getTipo() == TipoEvento.PROMOCAO) {

            System.out.println(
                nome + " recebeu uma promoção: "
                + evento.getProduto().getNome()
            );

            System.out.println(
                "Código: " + evento.getCodigoPromocional()
            );

            System.out.println("Link: " + evento.getLink());
        }
    }
}
