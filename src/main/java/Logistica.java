public class Logistica implements Listener {
    private static Logistica instance;

    private Logistica() {}

    public static Logistica getInstance() {
        if (instance == null) {
            instance = new Logistica();
        }
        return instance;
    }

    public void calcularEntrega() {}

    @Override
    public void evento(Event event) {
        if (event.getTipo() == EnumEvent.DISPONIBILIDADE) {
            System.out.println("Logística - Produto " + event.getProduto().getNome() + " disponível.\nCalculando melhor opção de entrega...");
            calcularEntrega();
        }
    }
}