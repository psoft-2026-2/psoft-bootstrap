public class Produto {

    private String nome;
    private double preco;
    private String link;
    private int codigoPromocional;

    public Produto(String nome, double preco, String link, int codigoPromocional) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
        this.nome = nome;
        this.preco = preco;
        this.link = link;
        this.codigoPromocional = codigoPromocional;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getLink() {
        return link;
    }

    public int getCodigoPromocional() {
        return codigoPromocional;
    }

    @Override
    public String toString() {
        return String.format("%s (R$ %.2f)", nome, preco);
    }
}
