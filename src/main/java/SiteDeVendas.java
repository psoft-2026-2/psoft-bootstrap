import java.util.ArrayList;
import java.util.List;

public class SiteDeVendas {
    private List<Produto> produtos;
    private List<Listener> interessados;
    private List<CodigoPromocional> cupons;

    public SiteDeVendas() {
        this.produtos = new ArrayList<>();
        this.interessados = new ArrayList<>();
        this.cupons = new ArrayList<>();
    }

    public void addProduto(String nome, double valor) {
        produtos.add(new Produto(nome, valor));
    }

    public String getProduto(Integer id) {
        return buscarProduto(id).toString();
    }

    public void deletaProduto(Integer id) {
        Produto produto = buscarProduto(id);
        produtos.remove(produto);
        for (Listener listener : interessados) {
            listener.removeProduto(id);
        }
    }

    public void addInteressado(String nome, Tipo tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de interessado nao pode ser nulo.");
        }
        switch (tipo) {
            case USUARIO:
                interessados.add(new UsuarioListener(nome));
                break;
            case LOGISTICA:
                interessados.add(new LogisticoListener(nome));
                break;
            case RECOMENDACAO:
                interessados.add(new RecomendaListener(nome));
                break;
        }
    }

    public void notificar() {
        for (Listener listener : interessados) {
            for (Produto produto : listener.getProdutos()) {
                listener.notificar("Estado atual de " + produto.getNome() + ": " + produto);
            }
        }
    }

    public void demonstrarInteresse(Integer idInteressado, Integer idProduto) {
        Listener listener = buscarInteressado(idInteressado);
        Produto produto = buscarProduto(idProduto);
        listener.addProduto(produto);
    }

    public List<Produto> getProdutosInteresse(Integer idInteressado) {
        return buscarInteressado(idInteressado).getProdutos();
    }

    public void removeInteresse(Integer idInteressado, Integer idProduto) {
        Listener listener = buscarInteressado(idInteressado);
        buscarProduto(idProduto);
        listener.removeProduto(idProduto);
    }

    public void setDisponibilidade(Integer idProduto, boolean disponivel) {
        Produto produto = buscarProduto(idProduto);
        produto.setDisponivel(disponivel);
        String status = disponivel ? "disponivel" : "indisponivel";
        notificarInteressados(produto, "Produto '" + produto.getNome() + "' agora esta " + status + ".");
    }

    public boolean getDisponibilidade(Integer idProduto) {
        return buscarProduto(idProduto).getDisponivel();
    }

    public void setPromocao(Integer idProduto, boolean promocao) {
        Produto produto = buscarProduto(idProduto);
        produto.setPromo(promocao);
        String status = promocao ? "entrou em promocao" : "saiu de promocao";
        notificarInteressados(produto, "Produto '" + produto.getNome() + "' " + status + ".");
    }

    public boolean getPromocao(Integer idProduto) {
        return buscarProduto(idProduto).getPromo();
    }

    public String getCupom(Integer idCupom) {
        if (idCupom == null || idCupom < 0 || idCupom >= cupons.size()) {
            throw new IllegalArgumentException("Cupom nao encontrado para o id: " + idCupom);
        }
        return cupons.get(idCupom).toString();
    }

    public void addCupom(Integer idProduto, double desconto) {
        Produto produto = buscarProduto(idProduto);
        CodigoPromocional cupom = new CodigoPromocional(produto, desconto);
        cupons.add(cupom);
        notificarInteressados(
                produto,
                "Novo cupom para '" + produto.getNome() + "' com desconto de " + desconto + "."
        );
    }

    private Produto buscarProduto(Integer id) {
        if (id != null) {
            for (Produto produto : produtos) {
                if (id.equals(produto.getId())) {
                    return produto;
                }
            }
        }
        throw new IllegalArgumentException("Produto nao encontrado para o id: " + id);
    }

    private Listener buscarInteressado(Integer id) {
        if (id != null) {
            for (Listener listener : interessados) {
                if (id.equals(listener.getId())) {
                    return listener;
                }
            }
        }
        throw new IllegalArgumentException("Interessado nao encontrado para o id: " + id);
    }

    private void notificarInteressados(Produto produto, String mensagem) {
        for (Listener listener : interessados) {
            if (listener.getProdutos().contains(produto)) {
                listener.notificar(mensagem);
            }
        }
    }
}
