public class Acessorio  extends  Produto{

    

    public Acessorio(String nome, String descricao, double preco) {
        super(nome, descricao, preco);
    }

    @Override
    public double calularPreco() {
       return this.preco; 
    }

    @Override
    public String consultarComposicao() {
        return  "Acessório: " + getNome() + " (" + getDescricao() + ") - R$ " + calularPreco(); 
    }

    
}
