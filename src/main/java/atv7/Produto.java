package atv7;
import java.util.*;

public class Produto {

    private int id;
    private String nome;
    private double preco;
    private double frete;
    private boolean disponibilidade;
    private List<Componente> componentes = new ArrayList<>();

    public Produto(int id, String nome, double preco, double frete, boolean disponibilidade) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.frete = frete;
        this.disponibilidade = disponibilidade;
    }

    public void add(Componente c) {
        if (c == null) {
            throw new IllegalArgumentException("O componente não pode ser nulo.");
        }
        if (!componentes.contains(c)) {
            componentes.add(c);
        }
    }

    public void remover(int id) {
        componentes.removeIf(c -> c.getId() == id);
    }

    
    public void dispararDisponibilidade(String link) {
        if (disponibilidade) {
            return;
        }
        setDisponibilidade(true);
        ProdutoEvent evento = new ProdutoEvent(link, null);
        for (Componente c : new ArrayList<>(componentes)) {
            exibir(c.produtoDisponivel(evento));
        }
    }

    public void dispararPromocao(String link, String codigoPromocional) {
        enviarPromocao(new ProdutoEvent(link, codigoPromocional));
    }

    private void enviarPromocao(ProdutoEvent evento) {
        for (Componente c : new ArrayList<>(componentes)) {
            exibir(c.promocaoProduto(evento));
        }
    }

    private void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    public void marcarIndisponivel() {
        setDisponibilidade(false);
    }

    private void exibir(String mensagem) {
        if (mensagem != null && !mensagem.isEmpty()) {
            System.out.println(mensagem);
        }
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getFrete() {
        return frete;
    }

    public void setFrete(double frete) {
        this.frete = frete;
    }

    public boolean isDisponivel() {
        return disponibilidade;
    }
}
