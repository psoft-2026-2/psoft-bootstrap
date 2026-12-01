import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class KitProduto implements Componente {
    private String codigo;
    private Map<String, Componente> itens;

    public KitProduto(String codigo) {
        this.codigo = codigo;
        this.itens = new HashMap<>();
    }

    public boolean adicionarItem(Componente c) {
        return this.itens.put(c.getCodigo(), c) != null;
    }

    public boolean removerItem(String codigo) {
        return this.itens.remove(codigo) != null;
    }

    public List<Componente> consultarItens() {
        return new ArrayList<>(this.itens.values());
    }

    @Override
    public String mostrar() {
        StringBuilder sb = new StringBuilder();

        sb.append("[Kit] (Total: R$ " + this.consultarPreco() + ") {").append('\n');
        for (Componente c : itens.values()) sb.append(c.mostrar()).append(',');
        sb.append('\n').append('}');

        return sb.toString();
    }

    @Override
    public double consultarPreco() {
        double preco = 0;
        for (Componente c : itens.values()) preco += c.consultarPreco();

        return preco;
    }

    @Override
    public String getCodigo() {
        return this.codigo;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof KitProduto) {
            return this.codigo.equals(((KitProduto) o).codigo);
        }

        return false;
    }

    @Override
    public int hashCode() {
        return this.codigo.hashCode();
    }
}
