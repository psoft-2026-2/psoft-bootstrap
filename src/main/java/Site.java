import java.util.ArrayList;
import java.util.List;

public class Site {

    private List<Produto> produtosDisponiveis;
    private List<Produto> produtoPromocao;
    private List<Cliente> clientes;
    private List<Notificado> interessadoProduto;
    private Notificado agenteLogistica;
    private Notificado agenteRecomendacao;

    public Site() {
        this.produtosDisponiveis = new ArrayList<>();
        this.produtoPromocao = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.interessadoProduto = new ArrayList<>();
        this.agenteLogistica = new AgenteLogistica();
        this.agenteRecomendacao = new AgenteRecomendacao();
    }

    public void notificarCliente(Notificado cliente, String link) {
        cliente.notificarCliente(link);
    }

    public void notificarPromo(Notificado cliente, String link, String code) {
        cliente.notificarClientePromo(link, code);
    }

    public void notificarLogistica(Notificado agente) {
        agente.notificarAgenteLogistica();
    }

    public void notificarRecomendacao(Notificado agente) {
        agente.notificarAgenteRecomendacao();
    }

    public void cadastrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void cadastrarInteressado(Notificado interessado) {
        interessadoProduto.add(interessado);
    }

    public void cadastrarProduto(Produto prod) {
        produtosDisponiveis.add(prod);
        for (Notificado interessado : interessadoProduto) {
            notificarCliente(interessado, "https://site.com/produtos");
        }
        notificarLogistica(agenteLogistica);
        notificarRecomendacao(agenteRecomendacao);
    }

    public void cadastrarPromo(Produto prod) {
        produtoPromocao.add(prod);
        for (Cliente cliente : clientes) {
            notificarPromo(cliente, "https://site.com/promocoes", "PROMO10");
        }
    }
}
