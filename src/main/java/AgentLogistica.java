import java.util.ArrayList;
import java.util.List;

public class AgentLogistica extends ProdutoAdapter {

    private List<String> regioes;

    public AgentLogistica(List<String> regioes) {
        if (regioes == null) throw new IllegalArgumentException("As regiões não foram informadas");
        this.regioes = new ArrayList<>(regioes);
    }

    @Override
    public void notificaDisponibilidadeProduto(ProdutoEvent p) {
        for (String regiao : this.regioes) {
            System.out.println("Calculando a melhor opção de entrega para o produto em "
                    + p.getProduto().getLink() + " na região " + regiao);
        }
    }
}
