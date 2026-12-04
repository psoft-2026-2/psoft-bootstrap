public class Loja {
    private final String nome;

    public Loja(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome da loja é obrigatório");
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
