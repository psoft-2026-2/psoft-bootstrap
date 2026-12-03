package atividade7;

public class Usuario implements DisponibilidadeObserver, PromocaoObserver {
    private final String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    public void criarAlerta(Produto produto) {
        produto.adicionarObserverDisponibilidade(this);
        produto.adicionarObserverPromocao(this);
    }

    public void removerAlerta(Produto produto) {
        produto.removerObserverDisponibilidade(this);
        produto.removerObserverPromocao(this);
    }

    @Override
    public void aoFicarDisponivel(Produto produto) {
        System.out.println("[Usuário " + nome + "] " + produto.getNome()
                + " está disponível! Acesse: " + produto.getLinkLoja());
    }

    @Override
    public void aoEntrarEmPromocao(Produto produto) {
        System.out.println("[Usuário " + nome + "] " + produto.getNome()
                + " entrou em promoção! Acesse: " + produto.getLinkLoja()
                + " | Código promocional: " + produto.getCodigoPromocional());
    }

    public String getNome() { return nome; }
}
