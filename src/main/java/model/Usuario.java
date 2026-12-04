import java.util.HashMap;
import java.util.Map;

public class Usuario implements ObserverDisponivel, ObserverPromo {

    private final String nome;
    private final String senha;
    private final String email;
    private String endereco;
    private final Map<String, Produto> listaProdutos = new HashMap<>();

    public Usuario(String nome, String senha, String email, String endereco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do usuário é obrigatório.");
        }
        this.nome = nome;
        this.senha = senha;
        this.email = email;
        this.endereco = endereco;
    }

    // Cria um alerta: o usuário passa a acompanhar o produto e a receber as duas notificações.
    public void criaAlerta(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto do alerta é obrigatório.");
        }
        listaProdutos.put(produto.getNome(), produto);
        produto.adicionaObserverDisponivel(this);
        produto.adicionaObserverPromo(this);
    }

    @Override
    public String notificaDisponivel(Produto produto) {
        return "[Notificação para " + nome + " <" + email + ">] O produto \"" + produto.getNome()
                + "\" está disponível! Acesse: " + produto.getLinkProduto();
    }

    @Override
    public String notificaPromocao(Produto produto) {
        return "[Notificação para " + nome + " <" + email + ">] O produto \"" + produto.getNome()
                + "\" entrou em promoção! Acesse: " + produto.getLinkProduto()
                + " | Código promocional: " + produto.getCodigoPromo();
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Map<String, Produto> getListaProdutos() {
        return Map.copyOf(listaProdutos);
    }
}
