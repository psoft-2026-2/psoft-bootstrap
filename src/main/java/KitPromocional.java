import java.util.*;

public class KitPromocional implements Elemento {

    private String nome;
    private List<Elemento> elementos;

    public KitPromocional(String nome) {
        this.nome = nome;
        this.elementos = new ArrayList<Elemento>();
    }

    public String getNome() {
        return nome;
    }

    public List<Elemento> getElementos() {
        return new ArrayList<Elemento>(elementos);
    }

    public double getPreco() {
        double total = 0;

        for (Elemento e : elementos) {
            total += e.getPreco();
        }

        return total;
    }

    public void addElemento(Elemento e) {
        this.elementos.add(e);
    }

    public void removeElemento(Elemento e) {
        this.elementos.remove(e);
    }

    public String getNomeProdutos() {
        StringBuilder sb = new StringBuilder();

        for (Elemento e : elementos) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(e.getNome());
            if (e instanceof KitPromocional) {
                sb.append(" (").append(((KitPromocional) e).getNomeProdutos()).append(")");
            }
        }

        return sb.toString();
    }

}
