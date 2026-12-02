package com.psoft.monitoramento.model;

import java.math.BigDecimal;
import java.net.URI;
import java.net.URISyntaxException;

/**
 * Representa a comercialização de um produto em uma loja específica.
 *
 * <p>A oferta concentra os dados que variam por loja: preço, link,
 * disponibilidade e promoção. O produto e a loja são referências
 * obrigatórias e imutáveis.</p>
 *
 * <p>Uma oferta é criada inicialmente indisponível e fora de promoção.
 * Esses estados só podem ser alterados pelos métodos específicos desta
 * classe, garantindo que o código promocional permaneça consistente com
 * o estado de promoção.</p>
 */
public class Oferta {

    private final Produto produto;
    private final Loja loja;
    private final String link;

    private BigDecimal precoAtual;
    private boolean disponivel;
    private boolean emPromocao;
    private String codigoPromocional;

    public Oferta(
            Produto produto,
            Loja loja,
            BigDecimal precoAtual,
            String link
    ) {
        validarProduto(produto);
        validarLoja(loja);
        validarPreco(precoAtual);
        validarLink(link);

        this.produto = produto;
        this.loja = loja;
        this.precoAtual = precoAtual;
        this.link = link;
        this.disponivel = false;
        this.emPromocao = false;
        this.codigoPromocional = null;
    }

    private static void validarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException(
                    "O produto da oferta deve ser informado."
            );
        }
    }

    private static void validarLoja(Loja loja) {
        if (loja == null) {
            throw new IllegalArgumentException(
                    "A loja da oferta deve ser informada."
            );
        }
    }

    private static void validarPreco(BigDecimal preco) {
        if (preco == null) {
            throw new IllegalArgumentException(
                    "O preço da oferta deve ser informado."
            );
        }

        if (preco.signum() <= 0) {
            throw new IllegalArgumentException(
                    "O preço da oferta deve ser maior que zero."
            );
        }
    }

    private static void validarLink(String link) {
        if (link == null || link.isBlank()) {
            throw new IllegalArgumentException(
                    "O link da oferta deve ser informado."
            );
        }

        try {
            URI uri = new URI(link);
            String esquema = uri.getScheme();

            boolean esquemaValido = "http".equalsIgnoreCase(esquema)
                    || "https".equalsIgnoreCase(esquema);

            if (!esquemaValido
                    || uri.getHost() == null
                    || uri.getHost().isBlank()) {
                throw new IllegalArgumentException(
                        "O link da oferta deve ser uma URL HTTP ou HTTPS válida."
                );
            }
        } catch (URISyntaxException exception) {
            throw new IllegalArgumentException(
                    "O link da oferta deve ser uma URL HTTP ou HTTPS válida.",
                    exception
            );
        }
    }

    private static void validarCodigoPromocional(String codigoPromocional) {
        if (codigoPromocional == null || codigoPromocional.isBlank()) {
            throw new IllegalArgumentException(
                    "O código promocional deve ser informado quando a oferta"
                    + " estiver em promoção."
            );
        }
    }

    public void atualizarPreco(BigDecimal novoPreco) {
        validarPreco(novoPreco);
        this.precoAtual = novoPreco;
    }

    public void atualizarDisponibilidade(boolean disponivel) {
        this.disponivel = disponivel;
    }

    /**
     * Ativa a promoção da oferta. O código promocional é obrigatório e
     * permanece associado à oferta enquanto a promoção estiver ativa.
     */
    public void ativarPromocao(String codigoPromocional) {
        validarCodigoPromocional(codigoPromocional);

        this.codigoPromocional = codigoPromocional;
        this.emPromocao = true;
    }

    /**
     * Encerra a promoção e remove o código promocional associado.
     */
    public void encerrarPromocao() {
        this.emPromocao = false;
        this.codigoPromocional = null;
    }

    public Produto getProduto() {
        return produto;
    }

    public Loja getLoja() {
        return loja;
    }

    public BigDecimal getPrecoAtual() {
        return precoAtual;
    }

    public String getLink() {
        return link;
    }

    public boolean estaDisponivel() {
        return disponivel;
    }

    public boolean estaEmPromocao() {
        return emPromocao;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    @Override
    public String toString() {
        return "Oferta{"
                + "produto=" + produto
                + ", loja=" + loja
                + ", precoAtual=" + precoAtual.toPlainString()
                + ", link='" + link + '\''
                + ", disponivel=" + disponivel
                + ", emPromocao=" + emPromocao
                + ", codigoPromocional='" + codigoPromocional + '\''
                + '}';
    }
}
