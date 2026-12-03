package br.edu.psoft.atividade7;

import java.math.BigDecimal;
import java.util.Objects;

public final class OpcaoEntrega {
    private final Regiao regiao;
    private final BigDecimal custoFrete;
    private final int prazoEmDias;

    public OpcaoEntrega(Regiao regiao, BigDecimal custoFrete, int prazoEmDias) {
        this.regiao = Objects.requireNonNull(regiao, "A região é obrigatória.");
        this.custoFrete = Objects.requireNonNull(custoFrete, "O custo do frete é obrigatório.");
        if (custoFrete.signum() < 0) {
            throw new IllegalArgumentException("O custo do frete não pode ser negativo.");
        }
        if (prazoEmDias < 0) {
            throw new IllegalArgumentException("O prazo não pode ser negativo.");
        }
        this.prazoEmDias = prazoEmDias;
    }

    public Regiao getRegiao() {
        return regiao;
    }

    public BigDecimal getCustoFrete() {
        return custoFrete;
    }

    public int getPrazoEmDias() {
        return prazoEmDias;
    }

    @Override
    public String toString() {
        return String.format("%s: frete R$ %s, prazo %d dia(s)",
                regiao, custoFrete.toPlainString(), prazoEmDias);
    }
}
