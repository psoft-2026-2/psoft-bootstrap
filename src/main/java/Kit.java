import java.util.ArrayList;
import java.util.List;

public class Kit  extends Produto{
    private List<Produto> itens; 

    


    public Kit(String nome, String descricao) {
        super(nome, descricao, 0.0);
        this.itens = new ArrayList<>();
    }

    public void adicionarProduto(Produto p){
        this.itens.add(p); 
    }

    public void removeProduto(Produto p){
        this.itens.remove(p); 
    }

    @Override
    public double calularPreco() {
        double total = 0; 
        for (Produto p : this.itens){
            total += p.calularPreco(); 
        }
        return  total; 

       
    }

    @Override
    public String consultarComposicao() {
        StringBuilder sb = new StringBuilder(); 
        sb.append("Kit: ").append(getNome()).append(" [Total: R$ ").append(calularPreco()).append("]\n");

        for (Produto item : this.itens){
            sb.append(" -").append(item.consultarComposicao().replace("\n", "\n  ")).append("\n");
        }

        return  sb.toString().trim(); 
    }
    
}
