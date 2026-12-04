import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Observer concreto: só reage quando um produto entra em promoção
public class AgenteRecomendacao extends Interessado {

    private List<Produto> recomendados = new ArrayList<>();

    @Override
    public void prodEmPromocao(Produto p) {
        if (!recomendados.contains(p)) {
            recomendados.add(p);
        }
        System.out.println("[Agente Recomendação] Lista de recomendados atualizada: " + recomendados);
    }

    public List<Produto> getRecomendados() {
        return Collections.unmodifiableList(recomendados);
    }
}
