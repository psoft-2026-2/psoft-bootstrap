import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Catalogo {
    private List<Integer> estoque;

    private static final Map<Integer, Double> precos = new HashMap<>();
    private static final Map<Integer, Kit> kits = new HashMap<>();

    public Catalogo() {
        this.estoque = new ArrayList<>();
    }

    public List<Integer> getEstoque() {
        return new ArrayList<>(estoque);
    }

    public boolean addEstoque(int id, int qtde) {
        validarId(id);
        validarQtde(qtde);
        for (int i = 0; i < qtde; i++) {
            estoque.add(id);
        }
        return true;
    }

    public boolean removeEstoque(int id, int qtde) {
        validarId(id);
        validarQtde(qtde);
        int ocorrencias = 0;
        for (int item : estoque) {
            if (item == id) {
                ocorrencias++;
            }
        }
        if (ocorrencias < qtde) {
            return false;
        }
        for (int i = 0; i < qtde; i++) {
            estoque.remove(Integer.valueOf(id));
        }
        return true;
    }

    static void registrarPreco(int id, double preco) {
        precos.put(id, preco);
    }

    static void registrarKit(Kit kit) {
        kits.put(kit.getId(), kit);
    }

    static double precoDe(int id) {
        return precoDe(id, new HashSet<>());
    }

    static double precoDe(int id, Set<Integer> visitados) {
        if (kits.containsKey(id)) {
            return kits.get(id).calcTotal(visitados);
        }
        Double preco = precos.get(id);
        if (preco == null) {
            throw new IllegalArgumentException("Id " + id + " nao cadastrado no catalogo");
        }
        return preco;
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
        return "Catalogo{estoque=" + estoque + "}";
    }
}
