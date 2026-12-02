package com.psoft.monitoramento.evento;

import com.psoft.monitoramento.model.Loja;
import com.psoft.monitoramento.model.Oferta;
import com.psoft.monitoramento.model.Produto;

import java.math.BigDecimal;

/**
 * Representa um evento ocorrido durante o monitoramento de uma oferta.
 *
 * <p>O evento é imutável e guarda um snapshot dos dados da oferta no
 * momento de sua criação. Alterações posteriores em preço, link ou código
 * promocional da oferta não modificam este objeto.</p>
 *
 * <p>A oferta é identificada pelo produto, pela loja e pelo link
 * capturados no evento. A própria {@link Oferta} não é armazenada para
 * evitar que seu estado mutável fosse exposto retroativamente.</p>
 */
public final class EventoProduto {

    private final TipoEventoProduto tipo;
    private final Produto produto;
    private final Loja loja;
    private final BigDecimal preco;
    private final String link;
    private final String codigoPromocional;

    public EventoProduto(
            TipoEventoProduto tipo,
            Oferta oferta,
            String codigoPromocional
    ) {
        validarTipo(tipo);
        validarOferta(oferta);
        validarCodigoPromocional(tipo, codigoPromocional);

        this.tipo = tipo;
        this.produto = oferta.getProduto();
        this.loja = oferta.getLoja();
        this.preco = oferta.getPrecoAtual();
        this.link = oferta.getLink();
        this.codigoPromocional = codigoPromocional;
    }

    private static void validarTipo(TipoEventoProduto tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException(
                    "O tipo do evento deve ser informado."
            );
        }
    }

    private static void validarOferta(Oferta oferta) {
        if (oferta == null) {
            throw new IllegalArgumentException(
                    "A oferta do evento deve ser informada."
            );
        }
    }

    private static void validarCodigoPromocional(
            TipoEventoProduto tipo,
            String codigoPromocional
    ) {
        if (tipo == TipoEventoProduto.PRODUTO_EM_PROMOCAO) {
            if (codigoPromocional == null || codigoPromocional.isBlank()) {
                throw new IllegalArgumentException(
                        "O evento de promoção deve informar o código promocional."
                );
            }

            return;
        }

        if (codigoPromocional != null) {
            throw new IllegalArgumentException(
                    "O evento de disponibilidade não deve possuir código promocional."
            );
        }
    }

    public TipoEventoProduto getTipo() {
        return tipo;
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

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    @Override
    public String toString() {
        return "EventoProduto{"
                + "tipo=" + tipo
                + ", produto=" + produto
                + ", loja=" + loja
                + ", preco=" + preco.toPlainString()
                + ", link='" + link + '\''
                + ", codigoPromocional='" + codigoPromocional + '\''
                + '}';
    }
}
