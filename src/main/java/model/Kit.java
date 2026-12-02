import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kit implements Catalogo {
    private String nome;
    private String descricao;
    private List<Catalogo> itens = new ArrayList<>();

    public Kit(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    // Lista somente leitura: quem quiser alterar o kit tem que passar pelo MontarKit.
    public List<Catalogo> getComposicao() {
        return Collections.unmodifiableList(itens);
    }

    // Sem "public": só classes do mesmo pacote (o MontarKit) conseguem alterar.
    void adicionarItem(Catalogo item) {
        itens.add(item);
    }

    void removerItem(Catalogo item) {
        itens.remove(item);
    }

    // Verifica se o alvo está dentro deste kit, em qualquer nível.
    boolean contem(Catalogo alvo) {
        for (Catalogo item : itens) {
            if (item == alvo) {
                return true;
            }
            if (item instanceof Kit && ((Kit) item).contem(alvo)) {
                return true;
            }
        }
        return false;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    // Soma o preço de cada item; se o item for outro Kit, ele mesmo soma os seus.
    public double getPreco() {
        double total = 0;
        for (Catalogo item : itens) {
            total += item.getPreco();
        }
        return total;
    }
}