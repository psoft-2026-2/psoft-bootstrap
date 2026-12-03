package br.edu.psoft.atividade7;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public final class Oferta {
    private final String id;
    private final Produto produto;
    private final Loja loja;
    private final String link;
    private final Map<Regiao, OpcaoEntrega> opcoesEntrega = new LinkedHashMap<>();

    private volatile BigDecimal preco;
    private volatile boolean disponivel;
    private volatile boolean emPromocao;
    private volatile String codigoPromocional;

    Oferta(String id, Produto produto, Loja loja, BigDecimal preco, String link) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador da oferta é obrigatório.");
        }
        if (link == null || link.trim().isEmpty()) {
            throw new IllegalArgumentException("O link da oferta é obrigatório.");
        }
        this.id = id.trim();
        this.produto = Objects.requireNonNull(produto, "O produto é obrigatório.");
        this.loja = Objects.requireNonNull(loja, "A loja é obrigatória.");
        atualizarPreco(preco);
        this.link = link.trim();
    }

    public String getId() {
        return id;
    }

    public Produto getProduto() {
        return produto;
    }

    public Loja getLoja() {
        return loja;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public String getLink() {
        return link;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public boolean isEmPromocao() {
        return emPromocao;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    public synchronized void atualizarPreco(BigDecimal novoPreco) {
        BigDecimal valor = Objects.requireNonNull(novoPreco, "O preço é obrigatório.");
        if (valor.signum() < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        preco = valor;
    }

    public synchronized void atualizarOpcaoEntrega(OpcaoEntrega opcao) {
        OpcaoEntrega valor = Objects.requireNonNull(opcao, "A opção de entrega é obrigatória.");
        opcoesEntrega.put(valor.getRegiao(), valor);
    }

    public synchronized Optional<OpcaoEntrega> getOpcaoEntrega(Regiao regiao) {
        return Optional.ofNullable(opcoesEntrega.get(
                Objects.requireNonNull(regiao, "A região é obrigatória.")));
    }

    public synchronized Map<Regiao, OpcaoEntrega> getOpcoesEntrega() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(opcoesEntrega));
    }

    public void atualizarDisponibilidade(boolean novaDisponibilidade) {
        synchronized (this) {
            if (disponivel == novaDisponibilidade) {
                return;
            }
            disponivel = novaDisponibilidade;
        }

        if (novaDisponibilidade) {
            produto.notificarDisponibilidade(this);
        } else {
            produto.notificarIndisponibilidade(this);
        }
    }

    public void marcarDisponivel() {
        atualizarDisponibilidade(true);
    }

    public void marcarIndisponivel() {
        atualizarDisponibilidade(false);
    }

    public void iniciarPromocao(String codigoPromocional) {
        if (codigoPromocional == null || codigoPromocional.trim().isEmpty()) {
            throw new IllegalArgumentException("O código promocional é obrigatório.");
        }
        boolean entrouEmPromocao;
        synchronized (this) {
            entrouEmPromocao = !emPromocao;
            emPromocao = true;
            this.codigoPromocional = codigoPromocional.trim();
        }
        if (entrouEmPromocao) {
            produto.notificarEntradaEmPromocao(this);
        }
    }

    public void encerrarPromocao() {
        boolean saiuDaPromocao;
        synchronized (this) {
            saiuDaPromocao = emPromocao;
            emPromocao = false;
            codigoPromocional = null;
        }
        if (saiuDaPromocao) {
            produto.notificarSaidaDePromocao(this);
        }
    }

    @Override
    public String toString() {
        return produto.getNome() + " — " + loja.getNome() + " (R$ " + preco.toPlainString() + ")";
    }
}
