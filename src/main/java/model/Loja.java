import java.util.ArrayList;
import java.util.List;

public class Loja {
    private List<Catalogo> catalogo = new ArrayList<>();
    private PainelLoja painel = new PainelLoja(catalogo);

    public PainelLoja getPainel() {
        return painel;
    }
}
