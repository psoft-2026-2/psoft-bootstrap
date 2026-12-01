import java.util.ArrayList;
import java.util.List;

public class Kit extends Elemento {

    private List<Elemento> elementos;
    private boolean promocional;

    public Kit(String nome, String descricao, boolean promocional) {
        super(nome, descricao);

        this.elementos = new ArrayList<>();
        this.promocional = promocional;
    }

    @Override
    public double getPreco() {
        double total = 0;

        for (Elemento elemento : elementos) {
            total += elemento.getPreco();
        }

        return total;
    }

    public void adicionar(Elemento elemento) {
        elementos.add(elemento);
    }

    public void remover(Elemento elemento) {
        elementos.remove(elemento);
    }

    public boolean consultar(Elemento elemento) {
        return elementos.contains(elemento);
    }

    public boolean isPromocional() {
        return promocional;
    }

    public void setPromocional(boolean promocional) {
        this.promocional = promocional;
    }

    @Override
    public void exibir() {
        System.out.println(
            "Kit: " + nome +
            " | Descrição: " + descricao +
            " | Preço total: R$ " + getPreco()
        );

        for (Elemento elemento : elementos) {
            elemento.exibir();
        }
    }
}