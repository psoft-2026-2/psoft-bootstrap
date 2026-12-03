import java.util.List;

public class Main {
    public static void main(String[] args) {
        Produto notebook = new Produto("Notebook X", "Informática", "https://loja.com/notebook-x", 4500.0);

        Usuario ana = new Usuario("Ana");
        Usuario bruno = new Usuario("Bruno");

        ana.criarAlerta(notebook, TipoAlerta.DISPONIBILIDADE);
        bruno.criarAlerta(notebook, TipoAlerta.PROMOCAO);

        notebook.adicionarObserver(new AgenteLogistica(List.of("Nordeste", "Sudeste")));
        notebook.adicionarObserver(new AgenteRecomendacao());

        System.out.println("--- Produto passa a estar disponível ---");
        notebook.setDisponivel(true);

        System.out.println("\n--- Produto entra em promoção ---");
        notebook.entrarEmPromocao(3900.0, "PROMO10");
    }
}