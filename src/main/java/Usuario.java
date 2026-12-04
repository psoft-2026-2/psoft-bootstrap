public class Usuario extends ProdutoListener {
    private int id;
    private String nome;

    public Usuario(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    @Override
    public void notificaPromocao(ProdutoEvent PE) {
        System.out.println(nome + " recebeu a promoção " + PE.getCodigoPromocao() + ": " + PE.getLink());
    }

    @Override
    public void notificaDisponibilidade(ProdutoEvent PE) {
        System.out.println(nome + " recebeu um alerta de disponibilidade: " + PE.getLink());
    }

    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }
}
