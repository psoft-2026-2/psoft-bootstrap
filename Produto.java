import java.util.*;

public class Produto {
    private final String nome;
    private final String categoria;
    private final String linkLoja;
    private double preco;
    private double frete;
    private String codigoPromocional;
    private EstadoProduto estado = new Indisponivel();
    private final Map<TipoEvento, List<ProdutoObserver>> observers = new EnumMap<>(TipoEvento.class);

    public Produto(String nome, String categoria, String linkLoja, double preco, double frete) {
        this.nome = nome;
        this.categoria = categoria;
        this.linkLoja = linkLoja;
        this.preco = preco;
        this.frete = frete;
        for (TipoEvento e : TipoEvento.values()) observers.put(e, new ArrayList<>());
    }

    public void registrar(TipoEvento evento, ProdutoObserver o) {
        List<ProdutoObserver> lista = observers.get(evento);
        if (!lista.contains(o)) lista.add(o);
    }

    public void remover(TipoEvento evento, ProdutoObserver o) {
        observers.get(evento).remove(o);
    }

    void notificar(TipoEvento evento) {
        for (ProdutoObserver o : new ArrayList<>(observers.get(evento))) {
            o.atualizar(this, evento);
        }
    }

    public void tornarDisponivel()                    { estado.tornarDisponivel(this); }
    public void iniciarPromocao(String codigo)        { estado.iniciarPromocao(this, codigo); }
    public void encerrarPromocao()                    { estado.encerrarPromocao(this); }
    public void tornarIndisponivel()                  { estado.tornarIndisponivel(this); }

    void setEstado(EstadoProduto estado)              { this.estado = estado; }
    void setCodigoPromocional(String codigo)          { this.codigoPromocional = codigo; }

    public String getNome()              { return nome; }
    public String getCategoria()         { return categoria; }
    public String getLinkLoja()          { return linkLoja; }
    public double getPreco()             { return preco; }
    public double getFrete()             { return frete; }
    public String getCodigoPromocional() { return codigoPromocional; }
    public String getEstado()            { return estado.nome(); }
}