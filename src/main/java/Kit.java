import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Kit implements Componente {
    private String id;
    private String nome;
    private String descricao;
    private final List<Componente> composicao;

    public Kit(String id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.composicao = new ArrayList<>();
    }

    @Override
    public double consultaPreco() {
        double total = 0.0;
        for (Componente componente : composicao) {
            total += componente.consultaPreco();
        }
        return total;
    }

    @Override
    public boolean contem(Componente alvo) {
        if (this.equals(alvo)) {
            return true;
        }
        for (Componente componente : composicao) {
            if (componente.contem(alvo)) {
                return true;
            }
        }
        return false;
    }

    public void addProduto(Componente componente) {
        composicao.add(componente);
    }

    public boolean rmvProduto(Componente componente) {
        return composicao.remove(componente);
    }

    public List<Componente> consultaComposicao() {
        return composicao;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Kit kit = (Kit) o;
        return Objects.equals(id, kit.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return nome + " (" + descricao + ") - R$ " + consultaPreco();
    }
}
