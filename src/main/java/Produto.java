import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Produto implements ElementoKit {

    private String nome;
    private String descricao;
    private double preco;
    private ArrayList<Kit> kits;

    public Produto(String nome, String descricao, double preco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do produto nao pode ser vazio.");
        }
        if (descricao == null) {
            throw new IllegalArgumentException("Descricao do produto nao pode ser nula.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("Preco do produto nao pode ser negativo.");
        }
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.kits = new ArrayList<>();
    }

    public void adicionaKit(Kit kit) {
        if (kit == null) {
            throw new IllegalArgumentException("Kit nao pode ser nulo.");
        }
        if (!this.kits.contains(kit)) {
            this.kits.add(kit);
        }
        if (!kit.contemElemento(this)) {
            kit.adicionaElemento(this);
        }
    }

    public void removeKit(Kit kit) {
        if (kit == null) {
            return;
        }
        if (this.kits.remove(kit)) {
            while (kit.contemElemento(this)) {
                kit.removeElemento(this);
            }
        }
    }

    public String getDescricao() {
        return descricao;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public List<Kit> getKits() {
        return Collections.unmodifiableList(kits);
    }

    @Override
    public Double calculaPreco() {
        return preco;
    }

    @Override
    public String consultaElementoKit() {
        return String.format(Locale.US, "Produto: %s | %s | R$ %.2f", nome, descricao, preco);
    }
}
