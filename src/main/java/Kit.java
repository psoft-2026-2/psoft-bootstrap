import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kit implements ItemCatalogo {
    private String nome;
    private String descricao;
    private List<ItemCatalogo> itens;

    public Kit(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemCatalogo item) {
        if (item != null && item != this) {
            this.itens.add(item);
        }
    }

    public boolean removerItem(ItemCatalogo item) {
        return this.itens.remove(item);
    }

    public List<ItemCatalogo> getItens() {
        return Collections.unmodifiableList(this.itens);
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
        double total = 0.0;
        for (ItemCatalogo item : this.itens) {
            total += item.getPreco();
        }
        return total;
    }

    @Override
    public String consultarComposicao(String indentacao) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s+ [KIT] %s (%s) - Total: R$ %.2f\n", 
                indentacao, this.nome, this.descricao, this.getPreco()));
        
        for (ItemCatalogo item : this.itens) {
            sb.append(item.consultarComposicao(indentacao + "   ")).append("\n");
        }
        return sb.toString().stripTrailing();
    }
}