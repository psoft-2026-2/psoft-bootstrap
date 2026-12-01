import java.util.*;

public class LojaVirtual {

    private String nome;
    private String url;
    private List<Elemento> elementos;

    public LojaVirtual(String nome, String url) {
        this.nome = nome;
        this.url = url;
        this.elementos = new ArrayList<Elemento>();
    }

    public String getNome() {
        return nome;
    }

    public String getUrl() {
        return url;
    }

    public void addElemento(Elemento e) {
        this.elementos.add(e);
    }

    public void removeElemento(Elemento e) {
        this.elementos.remove(e);
    }

    public void addNoKit(KitPromocional k, Elemento e) {
        k.addElemento(e);
    }

    public List<Elemento> getElementos() {
        return new ArrayList<Elemento>(elementos);
    }

    public String getNomesProdutos() {
        StringBuilder sb = new StringBuilder();

        for (Elemento e : elementos) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(e.getNome());
        }

        return sb.toString();
    }

}
