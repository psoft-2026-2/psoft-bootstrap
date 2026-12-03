package monitoramento.observadores;

import java.util.ArrayList;
import java.util.List;

import monitoramento.Produto;
import monitoramento.Oferta;
import monitoramento.Evento;

public class AgenteLogistica implements Observador {

    private List<String> regioes;

    public AgenteLogistica(String... regioes) {
        this.regioes = new ArrayList<>();

        for (String regiao : regioes) {
            this.regioes.add(regiao);
        }
    }

    @Override
    public void atualizar(Produto produto, Oferta oferta,
                          Evento evento) {

        if (evento == Evento.DISPONIBILIDADE_ALTERADA
                && oferta.isDisponivel()) {

            calcularMelhoresEntregas(produto);
        }
    }

    public void calcularMelhoresEntregas(Produto produto) {

        System.out.println("\n=== AGENTE DE LOGISTICA ===");
        System.out.println("Produto: " + produto.getNome());

        for (String regiao : regioes) {

            Oferta melhorOferta = null;
            double menorCusto = Double.MAX_VALUE;

            for (Oferta atual : produto.getOfertas()) {

                if (atual.isDisponivel()) {

                    double frete = atual.getFrete(regiao);

                    if (frete != Double.MAX_VALUE) {

                        double custoTotal = atual.getPreco() + frete;

                        if (custoTotal < menorCusto) {
                            menorCusto = custoTotal;
                            melhorOferta = atual;
                        }
                    }
                }
            }

            System.out.println("\nRegiao: " + regiao);

            if (melhorOferta != null) {

                System.out.println(
                    "Melhor loja: "
                    + melhorOferta.getLoja().getNome()
                );

                System.out.println(
                    "Preco: R$ " + melhorOferta.getPreco()
                );

                System.out.println(
                    "Frete: R$ " + melhorOferta.getFrete(regiao)
                );

                System.out.println(
                    "Custo total: R$ " + menorCusto
                );

                System.out.println(
                    "Link: " + melhorOferta.getLinkAcesso()
                );

            } else {

                System.out.println(
                    "Nenhuma oferta disponivel para esta regiao."
                );
            }
        }
    }
}
