import java.util.Objects;

public class Usuario implements Interessado {
    private String nome;
    private String CPF;
    private int idade;

    public Usuario(String nome, String CPF, int idade) {
        this.nome = validarTexto(nome, "Nome nao pode ser nulo ou vazio");
        this.CPF = validarTexto(CPF, "CPF nao pode ser nulo ou vazio");
        if (idade < 0) {
            throw new IllegalArgumentException("Idade nao pode ser negativa");
        }
        this.idade = idade;
    }

    @Override
    public void notificarDisponibilidade(ProdutoEvent event) {
        Objects.requireNonNull(event, "Evento nao pode ser nulo");
        System.out.println("Ola " + nome + ", o produto " + event.getProduto().getNome()
                + " esta disponivel em: " + event.getLink());
    }

    @Override
    public void notificarPromocao(ProdutoEvent event) {
        Objects.requireNonNull(event, "Evento nao pode ser nulo");
        System.out.println("Ola " + nome + ", o produto " + event.getProduto().getNome()
                + " esta em promocao em: " + event.getLink()
                + ". Codigo promocional: " + event.getCodigoPromocional());
    }

    private static String validarTexto(String valor, String mensagem) {
        Objects.requireNonNull(valor, mensagem);
        if (valor.isBlank()) {
            throw new IllegalArgumentException(mensagem);
        }
        return valor;
    }
}
