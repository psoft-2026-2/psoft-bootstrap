package com.psoft.monitoramento.observadores;

import com.psoft.monitoramento.model.Loja;

import java.math.BigDecimal;

/**
 * Representa uma opção de entrega de uma loja para uma região de destino.
 *
 * <p>Os dados são fornecidos pela aplicação, pois o enunciado não define
 * tarifas, prazos ou transportadoras reais. O valor do frete é imutável e
 * usado pelo {@link AgenteLogistica} para selecionar a opção mais barata.</p>
 */
public final class OpcaoEntrega {

    private final Loja loja;
    private final String regiao;
    private final String transportadora;
    private final BigDecimal frete;

    public OpcaoEntrega(
            Loja loja,
            String regiao,
            String transportadora,
            BigDecimal frete
    ) {
        validarLoja(loja);
        validarTextoObrigatorio(regiao, "A região de destino");
        validarTextoObrigatorio(
                transportadora,
                "A transportadora da opção de entrega"
        );
        validarFrete(frete);

        this.loja = loja;
        this.regiao = regiao;
        this.transportadora = transportadora;
        this.frete = frete;
    }

    private static void validarLoja(Loja loja) {
        if (loja == null) {
            throw new IllegalArgumentException(
                    "A loja da opção de entrega deve ser informada."
            );
        }
    }

    private static void validarTextoObrigatorio(
            String valor,
            String descricao
    ) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(
                    descricao + " deve ser informada."
            );
        }
    }

    private static void validarFrete(BigDecimal frete) {
        if (frete == null) {
            throw new IllegalArgumentException(
                    "O frete da opção de entrega deve ser informado."
            );
        }

        if (frete.signum() < 0) {
            throw new IllegalArgumentException(
                    "O frete da opção de entrega não pode ser negativo."
            );
        }
    }

    public Loja getLoja() {
        return loja;
    }

    public String getRegiao() {
        return regiao;
    }

    public String getTransportadora() {
        return transportadora;
    }

    public BigDecimal getFrete() {
        return frete;
    }

    @Override
    public String toString() {
        return "OpcaoEntrega{"
                + "loja=" + loja
                + ", regiao='" + regiao + '\''
                + ", transportadora='" + transportadora + '\''
                + ", frete=" + frete.toPlainString()
                + '}';
    }
}
