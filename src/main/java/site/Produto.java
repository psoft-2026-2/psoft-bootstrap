package site;

import java.util.ArrayList;
import java.util.List;

public class Produto {
    private String nome;
    private String categoria;
    private List<Loja> lojas = new ArrayList<>();
    public Produto(String nome, String categoria) {
        this.nome = nome;
        this.categoria = categoria;
    }
    public String getNome() {
        return nome;
    }
    public String getCategoria() {
        return categoria;
    }
    public List<Loja> getLojas() {
        return lojas;
    }
    public void adicionarLoja(Loja loja) {
        lojas.add(loja);
    }
    public Loja getMelhorOferta(String regiao) {
        Loja melhorOferta = null;
        for (Loja loja : lojas) {
            Double frete = loja.getFrete(regiao);
            if (loja.isDisponivel() && frete != null) {
                if (melhorOferta == null || loja.getPrecoTotal(regiao) < melhorOferta.getPrecoTotal(regiao)) {
                    melhorOferta = loja;
                }
            }
        }
        return melhorOferta;
    }
}
