package monitoramento;

import java.util.ArrayList;
import java.util.List;

import monitoramento.observadores.Observador;

public class Produto {

    private String nome;
    private String categoria;

    private List<Observador> observadores;
    private List<Oferta> ofertas;

    public Produto(String nome, String categoria) {
        this.nome = nome;
        this.categoria = categoria;

        this.observadores = new ArrayList<>();
        this.ofertas = new ArrayList<>();
    }

    public void inscrever(Observador observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void remover(Observador observador) {
        observadores.remove(observador);
    }

    public void notificar(Oferta oferta, Evento evento) {
        for (Observador observador : new ArrayList<>(observadores)) {
            observador.atualizar(this, oferta, evento);
        }
    }

    public void adicionarOferta(Oferta oferta) {
        ofertas.add(oferta);
    }

    public void alterarPreco(Oferta oferta, double novoPreco) {
        oferta.setPreco(novoPreco);
        notificar(oferta, Evento.PRECO_ALTERADO);
    }

    public void alterarFrete(Oferta oferta, String regiao,
                             double novoFrete) {

        oferta.setFrete(regiao, novoFrete);
        notificar(oferta, Evento.FRETE_ALTERADO);
    }

    public void alterarDisponibilidade(Oferta oferta,
                                       boolean disponivel) {

        oferta.setDisponivel(disponivel);
        notificar(oferta, Evento.DISPONIBILIDADE_ALTERADA);
    }

    public void definirPromocao(Oferta oferta, String codigo) {
        oferta.setCodigoPromocional(codigo);
        notificar(oferta, Evento.PROMOCAO);
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public List<Oferta> getOfertas() {
        return new ArrayList<>(ofertas);
    }
}
