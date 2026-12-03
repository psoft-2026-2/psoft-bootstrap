package atv7;

import java.util.ArrayList;
import java.util.List;

public class MonitorProduto implements Subject {
    private List<Observer> observadores = new ArrayList<>();

    @Override
    public void addObserver(Observer observer) {
        observadores.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observadores.remove(observer);
    }

    @Override
    public void notifyObservers(EventoProduto evento) {
        for (Observer o : observadores) {
            o.atualizar(evento);
        }
    }

    public void produtoDisponivel(Produto p) {
        p.setDisponivel(true);
        notifyObservers(new EventoProduto(p, TipoEvento.DISPONIBILIDADE, p.getLink(), null));
    }

    public void produtoEmPromocao(Produto p, String codigoPromocional) {
        p.setEmPromocao(true);
        p.setCodigoPromocional(codigoPromocional);
        notifyObservers(new EventoProduto(p, TipoEvento.PROMOCAO, p.getLink(), codigoPromocional));
    }
}
