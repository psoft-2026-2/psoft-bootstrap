import java.util.HashMap;
import java.util.UUID;
import java.util.List;
import java.util.Map;

public class Loja {
    private Map<String, Componente> catalogo;

    public Loja() {
        this.catalogo = new HashMap<>();
    }

    public void adicionarProduto(String nome, String categoria, String descricao, double preco) {
        String codigo = UUID.randomUUID().toString();

        Produto novoProduto = null;
        switch (categoria.toLowerCase()) {
            case "acessorio":
                novoProduto = new Acessorio(codigo, nome, descricao, preco);
                break;
            case "computador":
                novoProduto = new Computador(codigo, nome, descricao, preco);
                break;
            case "livro":
                novoProduto = new Livro(codigo, nome, descricao, preco);
                break;
            default:
                throw new IllegalArgumentException("Categoria não reconhecida: " + categoria);
        }

        this.catalogo.put(codigo, novoProduto);
    }

    public void adicionarKit() {
        String codigo = UUID.randomUUID().toString();
        catalogo.put(codigo, new KitProduto(codigo));
    }

    public boolean adicionarItemKit(String codItem, String codKit) {
        KitProduto kit = recuperaKit(codKit);

        return kit.adicionarItem(recupera(codItem));
    }

    public boolean removerItemKit(String codItem, String codKit) {
        KitProduto kit = recuperaKit(codKit);
        existe(codItem);

        return kit.removerItem(codItem);
    }

    public List<Componente> consultarItensKit(String codKit) {
        KitProduto kit = recuperaKit(codKit);
        return kit.consultarItens();
    }

    public String mostrarItem(String codigo) {
        Componente c = recupera(codigo);
        return c.mostrar();
    }

    public double consultarPrecoItem(String codigo) {
        Componente c = recupera(codigo);
        return c.consultarPreco();
    }

    private KitProduto recuperaKit(String codKit) {
        Componente c = recupera(codKit);
        if (!(c instanceof KitProduto)) throw new ClassCastException(codKit + " não é um kit");

        return (KitProduto) c;
    }

    private Componente recupera(String codigo) {
        existe(codigo);
        return this.catalogo.get(codigo);
    }

    private void existe(String codigo) {
        if (!this.catalogo.containsKey(codigo)) throw new NullPointerException("Código " + codigo + " não existe");
    }
}
