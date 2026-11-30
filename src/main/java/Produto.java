public class Produto implements ItemLoja {
    private Long id;
    private final String nome;
    private final String descricao;
    private Double preco;

    public Produto(String nome, String descricao, Double preco){
     this.nome = nome;
     this.descricao = descricao;
     this.preco = preco;
    }

    @Override
    public Double getPreco(){
        return this.preco;
    }

    public String getNome(){
        return this.nome;
    }

    public Long getId(){
        return id;
    }

    @Override 
    public String getDescricao(){
        return this.descricao;
    }
}
