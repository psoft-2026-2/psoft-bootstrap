public class Cupom {
    private double valor;
    private String codigo;

    public Cupom(double valor, String codigo) {
        this.valor = valor;
        this.codigo = codigo;
    }

    public double getValor() {
        return valor;
    }

    public String getCodigo() {
        return codigo;
    }
}
