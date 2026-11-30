public class Computador  extends  Produto{

    
    public Computador(String nome, String descricao, double preco) {
        super(nome, descricao, preco);
    }

    @Override
    public double calularPreco() {
       return this.preco; 
    }

    @Override
    public String consultarComposicao() {
        return "Computador: " + getNome() + " (" + getDescricao() + ") - R$ " + calularPreco(); 
    }
    
}
