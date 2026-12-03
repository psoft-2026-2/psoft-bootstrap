package br.edu.psoft.atividade7;

import java.util.Objects;

public final class ResultadoEntrega {
    private final Oferta oferta;
    private final OpcaoEntrega opcaoEntrega;

    public ResultadoEntrega(Oferta oferta, OpcaoEntrega opcaoEntrega) {
        this.oferta = Objects.requireNonNull(oferta, "A oferta é obrigatória.");
        this.opcaoEntrega = Objects.requireNonNull(opcaoEntrega, "A opção de entrega é obrigatória.");
    }

    public Oferta getOferta() {
        return oferta;
    }

    public OpcaoEntrega getOpcaoEntrega() {
        return opcaoEntrega;
    }

    @Override
    public String toString() {
        return oferta.getLoja().getNome() + " — " + opcaoEntrega;
    }
}
