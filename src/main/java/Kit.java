import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kit implements ElementoKitPromocional {

    private String nome;
    private String descricao;
    private final List<ElementoKitPromocional> elementos = new ArrayList<>();

    public Kit() {
        this("Kit promocional", "Kit composto por produtos e/ou outros kits");
    }

    public Kit(String nome, String descricao) {
        setNome(nome);
        setDescricao(descricao);
    }

    @Override
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("nome não pode ser nulo nem vazio");
        }
        this.nome = nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("descricao não pode ser nula nem vazia");
        }
        this.descricao = descricao;
    }

    @Override
    public double getPreco() {
        double total = 0;
        for (ElementoKitPromocional elemento : elementos) {
            total += elemento.getPreco();
        }
        return total;
    }

    public void addProduto(ElementoKitPromocional produto) {
        if (produto == null) {
            throw new IllegalArgumentException("produto não pode ser nulo");
        }
        if (produto == this || (produto instanceof Kit kit && kit.contem(this))) {
            throw new IllegalArgumentException("adicionar criaria um ciclo no kit");
        }
        elementos.add(produto);
    }

    private boolean contem(ElementoKitPromocional alvo) {
        for (ElementoKitPromocional elemento : elementos) {
            if (elemento == alvo || (elemento instanceof Kit kit && kit.contem(alvo))) {
                return true;
            }
        }
        return false;
    }

    public void removerProduto(ElementoKitPromocional produto) {
        if (produto == null) {
            throw new IllegalArgumentException("produto não pode ser nulo");
        }
        elementos.remove(produto);
    }

    public List<ElementoKitPromocional> getElementos() {
        return Collections.unmodifiableList(elementos);
    }

    @Override
    public String toString() {
        return "Kit{nome='%s', preco=%.2f, itens=%d}"
                .formatted(nome, getPreco(), elementos.size());
    }
}
