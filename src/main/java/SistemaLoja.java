import java.util.HashMap;

public class SistemaLoja {
    private HashMap<Long, Produto> produtos;

    public SistemaLoja(){
        this.produtos = new HashMap<>();
    }
   
    public void addProduto(Produto produto){
        if (produtos.containsKey(produto.getId())) 
            throw new RuntimeException("Produto já cadastrado");
        produtos.put(produto.getId(), produto);
    }

    public Produto getProduto(Long id){
        if (!produtos.containsKey(id)) 
            throw new RuntimeException("Produto não cadastrado");
        return produtos.get(id);
    }

    public void removeProduto(Long id){
        if (!produtos.containsKey(id)) 
            throw new RuntimeException("Produto não cadastrado");
        produtos.remove(id);
    }

    public void promocaoProduto(Long id, Double promocao, String cupom){
        Produto produto = getProduto(id);
        if (produto == null) throw new RuntimeException("Produto não cadastrado");
        produto.promocao(promocao, cupom);
    }

    public void disponibilizarProduto(Long id, Double promocao, String cupom){
        Produto produto = getProduto(id);
        if (produto == null) throw new RuntimeException("Produto não cadastrado");
        produto.disponibilizar(promocao, cupom);
    }

    
    
}
