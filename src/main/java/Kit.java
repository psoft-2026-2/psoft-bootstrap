import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Kit implements ElementoKit {

    private String nome;
    private String descricao;
    private ArrayList<ElementoKit> elementos;

    public Kit(String nome, String descricao) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do kit nao pode ser vazio.");
        }
        if (descricao == null) {
            throw new IllegalArgumentException("Descricao do kit nao pode ser nula.");
        }
        this.nome = nome;
        this.descricao = descricao;
        this.elementos = new ArrayList<>();
    }

    public void adicionaElemento(ElementoKit elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Elemento do kit nao pode ser nulo.");
        }
        if (elemento == this) {
            throw new IllegalArgumentException("Um kit nao pode conter a si mesmo.");
        }
        if (elemento instanceof Kit subKit && subKit.contemNaHierarquia(this)) {
            throw new IllegalArgumentException("Composicao ciclica entre kits nao e permitida.");
        }
        this.elementos.add(elemento);
        if (elemento instanceof Produto produto && !produto.getKits().contains(this)) {
            produto.adicionaKit(this);
        }
    }

    public void removeElemento(ElementoKit elemento) {
        if (elemento == null) {
            return;
        }
        if (this.elementos.remove(elemento)
                && elemento instanceof Produto produto
                && !this.elementos.contains(produto)
                && produto.getKits().contains(this)) {
            produto.removeKit(this);
        }
    }

    public boolean contemElemento(ElementoKit elemento) {
        return this.elementos.contains(elemento);
    }

    private boolean contemNaHierarquia(Kit alvo) {
        if (this == alvo) {
            return true;
        }
        for (ElementoKit elemento : elementos) {
            if (elemento instanceof Kit subKit && subKit.contemNaHierarquia(alvo)) {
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

    public List<ElementoKit> getElementos() {
        return Collections.unmodifiableList(elementos);
    }

    @Override
    public Double calculaPreco() {
        double total = 0.0;
        for (ElementoKit elemento : elementos) {
            total += elemento.calculaPreco();
        }
        return total;
    }

    @Override
    public String consultaElementoKit() {
        return consultaElementoKit(0);
    }

    private String consultaElementoKit(int nivel) {
        StringBuilder sb = new StringBuilder();
        String prefixo = "  ".repeat(nivel) + (nivel > 0 ? "- " : "");
        sb.append(String.format(Locale.US, "%sKit: %s | %s | Total: R$ %.2f",
                prefixo, nome, descricao, calculaPreco()));

        String indentacaoFilho = "  ".repeat(nivel + 1) + "- ";
        for (ElementoKit elemento : elementos) {
            sb.append("\n");
            if (elemento instanceof Kit subKit) {
                sb.append(subKit.consultaElementoKit(nivel + 1));
            } else {
                sb.append(indentacaoFilho).append(elemento.consultaElementoKit());
            }
        }
        return sb.toString();
    }
}
