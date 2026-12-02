package com.psoft.monitoramento.observadores;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import com.psoft.monitoramento.model.Loja;
import com.psoft.monitoramento.model.Produto;
import com.psoft.monitoramento.observer.ObservadorProduto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Observador responsável por receber produtos que passaram a estar
 * disponíveis e, a partir dos eventos recebidos, selecionar a opção de
 * entrega de menor frete para uma região.
 *
 * <p>As opções de entrega são fornecidas pela aplicação na construção do
 * agente. O enunciado não define tarifas, prazos ou transportadoras reais,
 * portanto esta classe não cria valores logísticos próprios.</p>
 */
public class AgenteLogistica implements ObservadorProduto {

    private final List<EventoProduto> eventosRecebidos;
    private final List<OpcaoEntrega> opcoesEntrega;

    public AgenteLogistica() {
        this(List.of());
    }

    public AgenteLogistica(List<OpcaoEntrega> opcoesEntrega) {
        if (opcoesEntrega == null) {
            throw new IllegalArgumentException(
                    "A lista de opções de entrega deve ser informada."
            );
        }

        for (OpcaoEntrega opcao : opcoesEntrega) {
            if (opcao == null) {
                throw new IllegalArgumentException(
                        "A lista de opções de entrega não pode conter"
                        + " valores nulos."
                );
            }
        }

        this.eventosRecebidos = new ArrayList<>();
        this.opcoesEntrega = List.copyOf(opcoesEntrega);
    }

    @Override
    public void atualizar(EventoProduto evento) {
        if (evento == null) {
            throw new IllegalArgumentException(
                    "O evento recebido pelo agente de logística deve ser"
                    + " informado."
            );
        }

        if (evento.getTipo() != TipoEventoProduto.PRODUTO_DISPONIVEL) {
            return;
        }

        if (!eventosRecebidos.contains(evento)) {
            eventosRecebidos.add(evento);
        }
    }

    /**
     * Retorna uma visão não modificável dos eventos de disponibilidade
     * recebidos, na ordem em que foram entregues.
     */
    public List<EventoProduto> getEventosRecebidos() {
        return List.copyOf(eventosRecebidos);
    }

    /**
     * Seleciona a opção de entrega de menor frete para o produto e a região
     * informados.
     *
     * <p>Somente são consideradas opções de lojas nas quais o produto ficou
     * disponível, conforme os eventos {@code PRODUTO_DISPONIVEL} recebidos.
     * Em caso de empate, a primeira opção na ordem original é mantida.</p>
     *
     * @return a opção de menor frete ou {@link Optional#empty()} quando não
     *         houver opção compatível.
     */
    public Optional<OpcaoEntrega> calcularMenorFrete(
            Produto produto,
            String regiao
    ) {
        if (produto == null) {
            throw new IllegalArgumentException(
                    "O produto para o cálculo do frete deve ser informado."
            );
        }

        if (regiao == null || regiao.isBlank()) {
            throw new IllegalArgumentException(
                    "A região de destino deve ser informada."
            );
        }

        OpcaoEntrega menorOpcao = null;

        for (OpcaoEntrega opcao : opcoesEntrega) {
            if (!regiao.equals(opcao.getRegiao())) {
                continue;
            }

            if (!produtoDisponivelEm(produto, opcao.getLoja())) {
                continue;
            }

            if (menorOpcao == null
                    || opcao.getFrete().compareTo(menorOpcao.getFrete()) < 0) {
                menorOpcao = opcao;
            }
        }

        return Optional.ofNullable(menorOpcao);
    }

    private boolean produtoDisponivelEm(Produto produto, Loja loja) {
        for (EventoProduto evento : eventosRecebidos) {
            boolean mesmoProduto = evento.getProduto() == produto;
            boolean mesmaLoja = evento.getLoja() == loja;

            if (mesmoProduto && mesmaLoja) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {
        return "AgenteLogistica{"
                + "eventosRecebidos=" + eventosRecebidos.size()
                + ", opcoesEntrega=" + opcoesEntrega.size()
                + '}';
    }
}
