import java.util.ArrayList;
import java.util.List;

public class Sistema {
    private List<Produto> produtos;

    public Sistema() {
        this.produtos = new ArrayList<>(); 
    } 

    public void adicionar(Produto p){
        produtos.add(p); 
        System.out.println("Adicionado ao catálogo: " + p.getNome());

    }
    public void remover(Produto p){
        produtos.remove(p); 
        System.out.println("Removido do catálogo: " + p.getNome());

    }
    public void consultarComposicao(Produto p){
        System.out.println(p.consultarComposicao());
    }
    public void calcularPrecoProduto(Produto p) {
        System.out.println("Preço total de '" + p.getNome() + "': R$ " + p.calularPreco());
    }

    
}
