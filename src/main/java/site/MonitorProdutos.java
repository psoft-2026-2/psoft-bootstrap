package site;

import java.util.ArrayList;
import java.util.List;

public class MonitorProdutos {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<AgenteLogistica> agentesLogistica = new ArrayList<>();
    private List<AgenteRecomendacao> agentesRecomendacao = new ArrayList<>();
    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }
    public void adicionarAgenteLogistica(AgenteLogistica agente) {
        agentesLogistica.add(agente);
    }
    public void adicionarAgenteRecomendacao(AgenteRecomendacao agente) {
        agentesRecomendacao.add(agente);
    }
    public void produtoDisponivel(Produto produto, Loja loja) {
        loja.setDisponivel(true);
        for (Usuario usuario : usuarios) {
            usuario.atualizar(produto, loja, "DISPONIVEL");
        }
        for (AgenteLogistica agente : agentesLogistica) {
            agente.atualizar(produto, loja, "DISPONIVEL");
        }
    }
    public void produtoEmPromocao(Produto produto, Loja loja, String codigo) {
        loja.setCodigoPromocional(codigo);
        for (Usuario usuario : usuarios) {
            usuario.atualizar(produto, loja, "PROMOCAO");
        }
        for (AgenteRecomendacao agente : agentesRecomendacao) {
            agente.atualizar(produto, loja, "PROMOCAO");
        }
    }
    public void atualizarPreco(Loja loja, double novoPreco) {
        loja.setPreco(novoPreco);
    }
    public void atualizarFrete(Loja loja, String regiao, double novoFrete) {
        loja.adicionarFrete(regiao, novoFrete);
    }
}
