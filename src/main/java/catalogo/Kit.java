package catalogo;

import java.util.List;
import java.util.ArrayList;

public class Kit implements Produto {
    
    private List<Produto> produtos;
    private String nome;
    private String descricao;

    public Kit(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.produtos = new ArrayList<>();
    }

    public String adicionarProduto(Produto produtoNovo) {
        if (produtoNovo == null) throw new IllegalArgumentException("Produto não pode ser nulo.");
        
        if(produtoNovo == this){
            throw new IllegalArgumentException("Kit não pode conter a si mesmo");
        }

        if (produtoNovo.getNome() == null || produtoNovo.getDescricao() == null) {
            throw new IllegalArgumentException("Nome e descrição do produto são obrigatórios.");
        }

        produtos.add(produtoNovo);
        return "Produto adicionado com sucesso!";
    }

    public String removerProduto(Produto produto) {
        if (produtos.contains(produto)) {
            produtos.remove(produto);
            return "Produto removido com sucesso.";
        }
        return "Produto não está nesse kit.";
    }

    @Override
    public String getNome() {
        return this.nome;
    }

    @Override
    public String getDescricao() {
        return this.descricao;
    }

    @Override
    public double getPreco() {
        double total = 0;
        
        for (Produto prod : produtos) {
            total += prod.getPreco();
        }
        return total;
    }

    public List<Produto> consultarProdutos() {
        if (!produtos.isEmpty()) {
            return List.copyOf(produtos);
        }
        throw new NullPointerException("Não existem produtos dentro do kit.");
    }
    
}
