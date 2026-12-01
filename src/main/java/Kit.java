import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kit implements Oferta {
    private String nome;
    private String descricao;
    private List<Oferta> itens;

    public Kit(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Oferta item) {
        this.itens.add(item);
    }

    public void removerItem(Oferta item) {
        this.itens.remove(item);
    }

    public List<Oferta> consultarItens() {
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
    public double calcularPreco() {
        double total = 0.0;
        for(Oferta item : this.itens) {
            total += item.calcularPreco();
        }
        return total;
    }
}
