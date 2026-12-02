package com.psoft.monitoramento.model;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;

import java.math.BigDecimal;

/**
 * Representa uma notificação entregue a um usuário.
 *
 * <p>A notificação guarda apenas os dados necessários para apresentação e
 * não mantém referências a objetos mutáveis como {@link Oferta}. Assim, o
 * conteúdo permanece inalterado mesmo que a oferta seja atualizada depois.</p>
 */
public final class Notificacao {

    private final TipoEventoProduto tipo;
    private final String nomeProduto;
    private final String categoria;
    private final String nomeLoja;
    private final BigDecimal preco;
    private final String link;
    private final String codigoPromocional;

    public Notificacao(
            TipoEventoProduto tipo,
            String nomeProduto,
            String categoria,
            String nomeLoja,
            BigDecimal preco,
            String link,
            String codigoPromocional
    ) {
        validarTipo(tipo);
        validarTextoObrigatorio(nomeProduto, "O nome do produto");
        validarTextoObrigatorio(categoria, "A categoria do produto");
        validarTextoObrigatorio(nomeLoja, "O nome da loja");
        validarPreco(preco);
        validarTextoObrigatorio(link, "O link do produto");
        validarCodigoPromocional(tipo, codigoPromocional);

        this.tipo = tipo;
        this.nomeProduto = nomeProduto;
        this.categoria = categoria;
        this.nomeLoja = nomeLoja;
        this.preco = preco;
        this.link = link;
        this.codigoPromocional = codigoPromocional;
    }

    /**
     * Cria uma notificação a partir de um evento, copiando os dados do
     * snapshot do evento para esta notificação.
     */
    public static Notificacao de(EventoProduto evento) {
        if (evento == null) {
            throw new IllegalArgumentException(
                    "O evento da notificação deve ser informado."
            );
        }

        return new Notificacao(
                evento.getTipo(),
                evento.getProduto().getNome(),
                evento.getProduto().getCategoria(),
                evento.getLoja().getNome(),
                evento.getPreco(),
                evento.getLink(),
                evento.getCodigoPromocional()
        );
    }

    private static void validarTipo(TipoEventoProduto tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException(
                    "O tipo da notificação deve ser informado."
            );
        }
    }

    private static void validarTextoObrigatorio(
            String valor,
            String descricao
    ) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(
                    descricao + " deve ser informado."
            );
        }
    }

    private static void validarPreco(BigDecimal preco) {
        if (preco == null) {
            throw new IllegalArgumentException(
                    "O preço da notificação deve ser informado."
            );
        }

        if (preco.signum() <= 0) {
            throw new IllegalArgumentException(
                    "O preço da notificação deve ser maior que zero."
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
                        "A notificação de promoção deve informar o código"
                        + " promocional."
                );
            }

            return;
        }

        if (codigoPromocional != null) {
            throw new IllegalArgumentException(
                    "A notificação de disponibilidade não deve possuir"
                    + " código promocional."
            );
        }
    }

    public TipoEventoProduto getTipo() {
        return tipo;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getNomeLoja() {
        return nomeLoja;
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
        return "Notificacao{"
                + "tipo=" + tipo
                + ", nomeProduto='" + nomeProduto + '\''
                + ", categoria='" + categoria + '\''
                + ", nomeLoja='" + nomeLoja + '\''
                + ", preco=" + preco.toPlainString()
                + ", link='" + link + '\''
                + ", codigoPromocional='" + codigoPromocional + '\''
                + '}';
    }
}
