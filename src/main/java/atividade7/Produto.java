
package atividade7;

import java.util.ArrayList;
import java.util.List;

public class Produto {

    private String nome;
    private String link;
    private boolean disponivel;
    private String codigoPromocional;
    private List<ListaDeProdutos> listaDeProdutos;

    public Produto(String nome, String link) {
        this.nome = nome;
        this.link = link;
        this.disponivel = false;
        this.listaDeProdutos = new ArrayList<>();
    }

    public void disponibilizar() {
        this.disponivel = true;

        ProdutoEvento evento = new ProdutoEvento(
            this, link, codigoPromocional
        );

        disparaDisponibilidade(evento);
    }

    public void entrarEmPromocao(String codigo) {
        this.codigoPromocional = codigo;

        ProdutoEvento evento = new ProdutoEvento(
            this, link, codigoPromocional
        );

        disparaPromocao(evento);
    }

    public void addListener(ListaDeProdutos listener) {
        if (!listaDeProdutos.contains(listener)) {
            listaDeProdutos.add(listener);
        }
    }

    public void removeListener(ListaDeProdutos listener) {
        listaDeProdutos.remove(listener);
    }

    private void disparaDisponibilidade(ProdutoEvento evento) {
        for (ListaDeProdutos listener : listaDeProdutos) {
            listener.produtoDisponivel(evento);
        }
    }

    private void disparaPromocao(ProdutoEvento evento) {
        for (ListaDeProdutos listener : listaDeProdutos) {
            listener.produtoEmPromocao(evento);
        }
    }

    public String getNome() {
        return nome;
    }
}
