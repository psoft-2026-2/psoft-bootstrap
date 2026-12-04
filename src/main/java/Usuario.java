public class Usuario implements Listener {
    private final String cpf;
    private String nome;
    private String contato;

    public Usuario(String cpf, String nome, String contato) {
        this.cpf = cpf;
        this.nome = nome;
        this.contato = contato;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public void criarAlerta(Produto produto) {
        produto.addListener(this);
    }

    public void removerAlerta(Produto produto) {
        produto.rmvListener(this);
    }

    @Override
    public void evento(Event event) {
        if (event.getTipo() == EnumEvent.DISPONIBILIDADE) {
            System.out.println(nome + ", o produto " + event.getProduto().getNome() + " está disponível.\nAcesse em: " + event.getLink());
        } else if (event.getTipo() == EnumEvent.PROMOCAO) {
            System.out.println(nome + ", o produto " + event.getProduto().getNome() + " está em promoção.\nAcesse em: " + event.getLink()
                    + "\nCódigo promocional: " + event.getCodigo());
        }
    }
}