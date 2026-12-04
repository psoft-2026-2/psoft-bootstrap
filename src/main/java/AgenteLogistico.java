public class AgenteLogistico extends ProdutoAdapter {
    private int id;

    public AgenteLogistico(int id) {
        this.id = id;
    }

    @Override
    public void notificaDisponibilidade(ProdutoEvent PE) {
        System.out.println("Agente logístico " + id + " recebeu um alerta de disponibilidade: " + PE.getLink());
    }

    public int getId() {
        return id;
    }
}
