package atv7;

public class AgenteLogistica extends ComponenteAdapter {

    private int id;

    public AgenteLogistica(int id) {
        this.id = id;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String produtoDisponivel(ProdutoEvent p) {
        return "[Logística #" + id + "] Produto disponível (" + p.getLink()
                + "): calculando melhor opção de entrega por região.";
    }
}