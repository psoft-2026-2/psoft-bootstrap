package catalogo;

public class Livro extends Produto{
    private final String autor; //coloquei so para ficar diferente

    public Livro(String nome, String descricao, double preco, String autor) {
        super(nome, descricao, preco);
        this.autor = autor;
    }

    public String getAutor(){
        return autor;
    }
    
}
