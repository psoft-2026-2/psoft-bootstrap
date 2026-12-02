package site;

import java.util.HashMap;
import java.util.Map;

public class Loja {
    private String nome;
    private double preco;
    private boolean disponivel;
    private String link;
    private String codigoPromocional;
    private Map<String, Double> fretes = new HashMap<>();
    public Loja(String nome, double preco, String link) {
        this.nome = nome;
        this.preco = preco;
        this.link = link;
        this.disponivel = false;
    }
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public boolean isDisponivel() {
        return disponivel;
    }
    public String getLink() {
        return link;
    }
    public String getCodigoPromocional() {
        return codigoPromocional;
    }
    public Double getFrete(String regiao) {
        return fretes.get(regiao);
    }
    public double getPrecoTotal(String regiao) {
        return preco + fretes.get(regiao);
    }
    public void adicionarFrete(String regiao, double valor) {
        fretes.put(regiao, valor);
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
    public void setCodigoPromocional(String codigo) {
        this.codigoPromocional = codigo;
    }
    public Set<String> getRegioes() {
        return fretes.keySet();
    }
}
