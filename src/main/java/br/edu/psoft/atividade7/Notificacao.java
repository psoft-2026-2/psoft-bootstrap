package br.edu.psoft.atividade7;

import java.time.LocalDateTime;
import java.util.Objects;

public final class Notificacao {
    public enum Tipo {
        DISPONIBILIDADE,
        PROMOCAO
    }

    private final Tipo tipo;
    private final String produtoId;
    private final String nomeProduto;
    private final String nomeLoja;
    private final String link;
    private final String codigoPromocional;
    private final LocalDateTime criadaEm;

    private Notificacao(Tipo tipo, Produto produto, Oferta oferta, String codigoPromocional) {
        this.tipo = Objects.requireNonNull(tipo, "O tipo da notificação é obrigatório.");
        Objects.requireNonNull(produto, "O produto é obrigatório.");
        Objects.requireNonNull(oferta, "A oferta é obrigatória.");
        this.produtoId = produto.getId();
        this.nomeProduto = produto.getNome();
        this.nomeLoja = oferta.getLoja().getNome();
        this.link = oferta.getLink();
        this.codigoPromocional = codigoPromocional;
        this.criadaEm = LocalDateTime.now();
    }

    public static Notificacao disponibilidade(Produto produto, Oferta oferta) {
        return new Notificacao(Tipo.DISPONIBILIDADE, produto, oferta, null);
    }

    public static Notificacao promocao(Produto produto, Oferta oferta) {
        String codigo = oferta.getCodigoPromocional();
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("A oferta em promoção precisa ter um código promocional.");
        }
        return new Notificacao(Tipo.PROMOCAO, produto, oferta, codigo);
    }

    public Tipo getTipo() {
        return tipo;
    }

    public String getProdutoId() {
        return produtoId;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public String getNomeLoja() {
        return nomeLoja;
    }

    public String getLink() {
        return link;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    public LocalDateTime getCriadaEm() {
        return criadaEm;
    }

    public String getMensagem() {
        if (tipo == Tipo.DISPONIBILIDADE) {
            return nomeProduto + " está disponível em " + nomeLoja + ".";
        }
        return nomeProduto + " entrou em promoção em " + nomeLoja
                + ". Código: " + codigoPromocional + ".";
    }

    @Override
    public String toString() {
        return getMensagem() + " Link: " + link;
    }
}
