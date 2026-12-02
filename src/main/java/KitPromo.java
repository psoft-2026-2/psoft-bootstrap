import java.util.ArrayList;
import java.util.List;

public class KitPromo {
    private List<Produto> produtos;
    private List<KitPromo> kits;
    private Long id;

    public KitPromo(Long id) {
        this.id = id;
        this.kits = new ArrayList<>();
        this.produtos = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public List<KitPromo> getKits() {
        return kits;
    }

    public void addKits(KitPromo kit) {
        this.kits.add(kit);
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void addProdutos(Produto produto) {
        this.produtos.add(produto);
    }

    public void removeProdutos(Long id) {
        for(Produto p : produtos){
            if(p.getId().equals(id)){
                produtos.remove(p);
                break;
            }
        }
    }

    public double ValorProduto(String nome){
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p.getValor();
            }
        }
        for (KitPromo k : kits) {
            double valorEncontrado = k.ValorProduto(nome);
            if (valorEncontrado != -1.0) {
                return valorEncontrado;
            }
        }
        return -1.0;
    }

    public double calculaValor(){
        double retorno = 0.0;
        for(Produto p : produtos){
            retorno += p.getValor();
        }
        if(kits.size() != 0){
            for(KitPromo k : kits){
                retorno += k.calculaValor();
            }
        }
        return retorno;
    }

    public String getComposition(){
        return "O Kit possui " + produtos.size() + " Produtos e " + kits.size() + " outros kits promocionais.";
    }

}
