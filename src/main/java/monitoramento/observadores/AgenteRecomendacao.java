package monitoramento.observadores;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import monitoramento.Produto;
import monitoramento.Oferta;
import monitoramento.Evento;

public class AgenteRecomendacao implements Observador {

    private Map<String, List<Produto>> recomendados;

    public AgenteRecomendacao() {
        this.recomendados = new HashMap<>();
    }

    @Override
    public void atualizar(Produto produto, Oferta oferta,
                          Evento evento) {

        if (evento == Evento.PROMOCAO) {
            atualizarRecomendacoes(produto);
        }
    }

    public void atualizarRecomendacoes(Produto produto) {

        String categoria = produto.getCategoria();

        List<Produto> lista = recomendados.get(categoria);

        if (lista == null) {
            lista = new ArrayList<>();
            recomendados.put(categoria, lista);
        }

        if (!lista.contains(produto)) {
            lista.add(produto);
        }

        exibirRecomendacoes();
    }

    public void exibirRecomendacoes() {

        System.out.println("\n=== LISTA DE RECOMENDACOES ===");

        for (String categoria : recomendados.keySet()) {

            System.out.println("\nCategoria: " + categoria);

            for (Produto produto : recomendados.get(categoria)) {

                System.out.println("- " + produto.getNome());
            }
        }
    }

    public Map<String, List<Produto>> getRecomendados() {

        Map<String, List<Produto>> copia = new HashMap<>();

        for (String categoria : recomendados.keySet()) {
            copia.put(
                categoria,
                new ArrayList<>(recomendados.get(categoria))
            );
        }

        return copia;
    }
}
