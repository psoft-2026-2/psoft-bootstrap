package catalogo;

public class Computador extends Produto {
    private final String marca; //so para ficar diferente

    public Computador(String nome, String descricao, double preco, String marca) {
        super(nome, descricao, preco);
        this.marca = marca;
    }
    
    public String getMarca(){
        return marca;
    }
}
