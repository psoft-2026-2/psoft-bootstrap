package monitoramento;

import java.util.HashMap;
import java.util.Map;

public class Oferta {

    private double preco;
    private boolean disponivel;
    private String linkAcesso;
    private String codigoPromocional;
    private Loja loja;

    private Map<String, Double> fretesPorRegiao;

    public Oferta(double preco, boolean disponivel,
                  String linkAcesso, String codigoPromocional,
                  Loja loja) {

        this.preco = preco;
        this.disponivel = disponivel;
        this.linkAcesso = linkAcesso;
        this.codigoPromocional = codigoPromocional;
        this.loja = loja;

        this.fretesPorRegiao = new HashMap<>();
    }

    public double getPreco() {
        return preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public String getLinkAcesso() {
        return linkAcesso;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    public Loja getLoja() {
        return loja;
    }

    public double getFrete(String regiao) {
        return fretesPorRegiao.getOrDefault(regiao, Double.MAX_VALUE);
    }

    public Map<String, Double> getFretesPorRegiao() {
        return new HashMap<>(fretesPorRegiao);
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

    public void setFrete(String regiao, double valor) {
        fretesPorRegiao.put(regiao, valor);
    }
}
