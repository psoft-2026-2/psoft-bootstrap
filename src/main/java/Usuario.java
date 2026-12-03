public class Usuario implements Interresado {
    private final String nome;
    private final String cpf;

    public Usuario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    @Override
    public void produtoDisponivel(InformacoesEvento evento) {
        System.out.printf("%s: %s está disponível. Loja: %s%n",
                nome, evento.getProduto().getNome(), evento.getLink());
    }

    @Override
    public void produtoEmPromocao(InformacoesEvento evento) {
        System.out.printf("%s: %s entrou em promoção. Loja: %s. Código: %s%n",
                nome, evento.getProduto().getNome(), evento.getLink(), evento.getCodigoPromocional());
    }
}
