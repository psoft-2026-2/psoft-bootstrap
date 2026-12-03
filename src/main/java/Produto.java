import java.util.ArrayList;
import java.util.List;

public class Produto {

    private Long id;
    private String nome;
    private String categoria;

    private List<Oferta> ofertas;
    private List<ObservadorProduto> observadores;

    public Produto(Long id, String nome, String categoria) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;

        this.ofertas = new ArrayList<>();
        this.observadores = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public List<Oferta> getOfertas() {
        return ofertas;
    }

    public void adicionarOferta(Oferta oferta) {
        ofertas.add(oferta);
    }

    public void adicionarObservador(ObservadorProduto observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void removerObservador(ObservadorProduto observador) {
        observadores.remove(observador);
    }

    public void notificarObservadores(
        EventoProduto evento,
        Oferta oferta
    ) {
        for (ObservadorProduto observador : observadores) {
            observador.atualizar(this, evento, oferta);
        }
    }

    public void tornarDisponivel(Oferta oferta) {
        oferta.alterarDisponibilidade(true);

        notificarObservadores(
            new ProdutoDisponivel(),
            oferta
        );
    }

    public void entrarEmPromocao(
        Oferta oferta,
        String codigo
    ) {
        oferta.ativarPromocao(codigo);

        notificarObservadores(
            new ProdutoEmPromocao(),
            oferta
        );
    }
}