import java.util.ArrayList;
import java.util.List;

public class AgenteLogistica extends ListenerAdapter {

    private List<String> regioes;

    public AgenteLogistica() {
        this.regioes = new ArrayList<>();
    }

    @Override
    public void notificaDisponivel(ProdutoEvent p) {
        for (String regiao : regioes) {
            System.out.println("Calculando melhor entrega de " + p.getLink() + " para " + regiao);
        }
    }
}
