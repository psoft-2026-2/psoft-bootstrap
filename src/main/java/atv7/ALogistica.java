package atv7;

public class ALogistica extends ProdutoAdapter {

    private final int id;

    public ALogistica(int id) {
        this.id = id;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void alertaDisponivel(ProdutoEvent prod) {
        System.out.println("[Logística " + id + "] Produto disponível em " + prod.getLink());
    }
}
