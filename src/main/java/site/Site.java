package site;

public class Site {
    private MonitorProdutos monitor;
    private Usuario usuario;
    private AgenteLogistica agenteLogistica;
    private AgenteRecomendacao agenteRecomendacao;
    public Site(String nomeUsuario) {
        monitor = new MonitorProdutos();
        usuario = new Usuario(nomeUsuario);
        agenteLogistica = new AgenteLogistica();
        agenteRecomendacao = new AgenteRecomendacao();
        monitor.adicionarUsuario(usuario);
        monitor.adicionarAgenteLogistica(agenteLogistica);
        monitor.adicionarAgenteRecomendacao(agenteRecomendacao);
    }
    public void adicionarLoja(Produto produto, Loja loja) {
        produto.adicionarLoja(loja);
    }
    public void notificarDisponibilidade(Produto produto, Loja loja) {
        monitor.produtoDisponivel(produto, loja);
    }
    public void notificarPromocao(Produto produto, Loja loja, String codigo) {
        monitor.produtoEmPromocao(produto, loja, codigo);
    }
    public void atualizarPreco(Loja loja, double novoPreco) {
        monitor.atualizarPreco(loja, novoPreco);
    }
    public void atualizarFrete(Loja loja, String regiao, double novoFrete) {
        monitor.atualizarFrete(loja, regiao, novoFrete);
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public AgenteLogistica getAgenteLogistica() {
        return agenteLogistica;
    }
    public AgenteRecomendacao getAgenteRecomendacao() {
        return agenteRecomendacao;
    }
}
