import java.util.ArrayList;
import java.util.List;

public class Kit implements Elemento {
    private List<Elemento> elementos;
    private String nome;
    private String descricao;

    public Kit(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.elementos = new ArrayList<>();
    }

    @Override
    public double calcularPreco() {
        double preco = 0;
        for (Elemento elemento : elementos) {
            preco += elemento.calcularPreco();
        }
        return preco;
    }

    public void adicionarElemento(Elemento elemento) {
        elementos.add(elemento);
    }

    public void removerElemento(Elemento elemento) {
        elementos.remove(elemento);
    }

    public List<Elemento> getElementos() {
        return elementos;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }
}
