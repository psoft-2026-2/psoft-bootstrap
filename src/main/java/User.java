public class User implements  Interessado{
    private String cpf;
    private String nome;

    public User(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    @Override
    public void recebeNotfPromocao(ProdutoPromocaoEvent evento) {
        System.out.println("Olá, " + nome + "! Um produto que você acompanha entrou em promoção.");
        System.out.println("Link: " + evento.getLink());
        System.out.println("Cupom: " + evento.getCodigo());
    }

    @Override
    public void recebeNotfDisponibilidade(ProdutoDisponivelEvent evento) {
        System.out.println("Olá, " + nome + "! Um produto que você acompanha está disponível.");
        System.out.println("Link: " + evento.getLink());
    }
}
