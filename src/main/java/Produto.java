public class Produto {
    private static int nextId = 1;

    private Integer id;
    private String nome;
    private double valor;
    private boolean estaDisponivel;
    private boolean emPromo;

    public Produto(String nome, double valor) {
        this.id = nextId++;
        this.nome = nome;
        this.valor = valor;
        this.estaDisponivel = true;
        this.emPromo = false;
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double novoValor) {
        this.valor = novoValor;
    }

    public boolean getDisponivel() {
        return estaDisponivel;
    }

    public void setDisponivel(boolean d) {
        this.estaDisponivel = d;
    }

    public boolean getPromo() {
        return emPromo;
    }

    public void setPromo(boolean p) {
        this.emPromo = p;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", valor=" + valor +
                ", estaDisponivel=" + estaDisponivel +
                ", emPromo=" + emPromo +
                '}';
    }
}
