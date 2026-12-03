import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Usuario {
    private String cpf;
    private String email;
    private String nome;
    private List<Produto> produtosAcompanhados;
    private List<Alteracao> alertas;
    private Map<Produto, List<Observadores>> observadoresPorProduto;

    public Usuario(String nome, String email, String cpf) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.produtosAcompanhados = new ArrayList<>();
        this.alertas = new ArrayList<>();
        this.observadoresPorProduto = new HashMap<>();
    }

    public void addAcompanhados(Produto produto) {
        if (produto != null && !produtosAcompanhados.contains(produto)) {
            produtosAcompanhados.add(produto);

            List<Observadores> observadores = new ArrayList<>();
            ObservadorDisponibilidade disponibilidade =
                new ObservadorDisponibilidade(produto.getId(), this);
            ObservadorPromocao promocao =
                new ObservadorPromocao(produto.getId(), this);

            observadores.add(disponibilidade);
            observadores.add(promocao);

            produto.addObserver(disponibilidade);
            produto.addObserver(promocao);

            observadoresPorProduto.put(produto, observadores);
        }
    }

    public void removeAcompanhados(Produto produto) {
        if (produtosAcompanhados.remove(produto)) {
            List<Observadores> observadores = observadoresPorProduto.remove(produto);

            if (observadores != null) {
                for (Observadores observador : observadores) {
                    produto.removeObserver(observador);
                }
            }
        }
    }

    public void addAlerta(Alteracao alerta) {
        if (alerta != null) {
            alertas.add(alerta);
        }
    }

    public void removeAlerta(Alteracao alerta) {
        alertas.remove(alerta);
    }

    public List<Alteracao> getAlertas() {
        return new ArrayList<>(alertas);
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Produto> getProdutosAcompanhados() {
        return new ArrayList<>(produtosAcompanhados);
    }
}
