import java.util.ArrayList;
import java.util.List;

public class Kit implements ItemLoja{
    private Long id;
    private final List<ItemLoja> itens;

    public Kit(Long id){
        this.id = id;
        this.itens = new ArrayList<>();
    }

    

    public void addItem(ItemLoja item){
        if (item.contem(this)) {
        throw new IllegalArgumentException("Não é possível adicionar: geraria um ciclo");
        }
        itens.add(item);
    }

    public void remove(ItemLoja item){
        if (itens.contains(item))
            itens.remove(item);
        else throw new IllegalArgumentException("Item não pertence ao kit.");
    }

    public List<ItemLoja> consultar() {
        return this.itens;
    }

    @Override
    public Double getPreco() {
       return itens.stream().mapToDouble(ItemLoja::getPreco).sum();
    }

    @Override
    public String getDescricao() {
        String descricao = "";
        for (ItemLoja p : itens)
            descricao = descricao + p.getDescricao() + "\n\n";
        return descricao;
    }

    @Override
    public Long getId() {
        return id;
    }
}