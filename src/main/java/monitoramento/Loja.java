package monitoramento;

public class Loja {

    private String nome;
    private String url;

    public Loja(String nome, String url) {
        this.nome = nome;
        this.url = url;
    }

    public String getNome() {
        return nome;
    }

    public String getUrl() {
        return url;
    }
}
