import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Kit {
    private int id;
    private List<Integer> itens;
    private double desconto;

    public Kit(int id, double desconto) {
        if (id < 0) {
            throw new IllegalArgumentException("Id do kit nao pode ser negativo");
        }
        this.id = id;
        this.itens = new ArrayList<>();
        setDesconto(desconto);
        Catalogo.registrarKit(this);
    }

    public int getId() {
        return id;
    }

    public List<Integer> getItens() {
        return new ArrayList<>(itens);
    }

    public double getDesconto() {
        return desconto;
    }

    public void setDesconto(double desconto) {
        if (!Double.isFinite(desconto) || desconto < 0 || desconto > 1) {
            throw new IllegalArgumentException("Desconto do kit deve ser finito e estar entre 0 e 1");
        }
        this.desconto = desconto;
    }

    public boolean addItem(int id, int qtde) {
        validarId(id);
        validarQtde(qtde);
        for (int i = 0; i < qtde; i++) {
            itens.add(id);
        }
        return true;
    }

    public boolean removeItem(int id, int qtde) {
        validarId(id);
        validarQtde(qtde);
        int ocorrencias = 0;
        for (int item : itens) {
            if (item == id) {
                ocorrencias++;
            }
        }
        if (ocorrencias < qtde) {
            return false;
        }
        for (int i = 0; i < qtde; i++) {
            itens.remove(Integer.valueOf(id));
        }
        return true;
    }

    public double calcTotal() {
        return calcTotal(new HashSet<>());
    }

    double calcTotal(Set<Integer> visitados) {
        if (!visitados.add(id)) {
            throw new IllegalStateException("Composicao ciclica detectada no kit " + id);
        }
        double soma = 0.0;
        for (int itemId : itens) {
            soma += Catalogo.precoDe(itemId, visitados);
        }
        visitados.remove(id);
        return soma * (1 - desconto);
    }

    private static void validarId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Id nao pode ser negativo");
        }
    }

    private static void validarQtde(int qtde) {
        if (qtde <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
    }

    public String toString() {
        return "Kit{id=" + id + ", itens=" + itens + ", desconto=" + desconto + "}";
    }
}
