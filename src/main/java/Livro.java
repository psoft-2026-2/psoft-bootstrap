public class Livro extends Produto {

    

    public Livro(String nome, String descricao, double preco) {
        super(nome, descricao, preco);
    }

    @Override
    public double calularPreco() {
        return this.preco; 
    }

    @Override
    public String consultarComposicao() {
        return  "Livro: " + getNome() + " (" + getDescricao() + ") - R$ " + calularPreco();

    }
    
}
