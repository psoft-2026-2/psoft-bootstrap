package atv7;

import java.util.ArrayList;
import java.util.List;

public class AlertaUsuario implements Observer {
    private List<Alerta> alertas = new ArrayList<>();

    public void addAlerta(Alerta alerta) {
        alertas.add(alerta);
    }

    @Override
    public void atualizar(EventoProduto evento) {
        for (Alerta a : alertas) {
            if (a.getProduto() == evento.getProduto()) {
                notificarUsuario(a.getUsuario(), evento);
            }
        }
    }

    public void notificarUsuario(Usuario u, EventoProduto evento) {
        String msg = "[Alerta] " + u.getNome() + " <" + u.getEmail() + ">: "
                + evento.getProduto().getNome() + " - " + evento.getTipo()
                + " - " + evento.getLink();
        if (evento.getTipo() == TipoEvento.PROMOCAO) {
            msg += " - codigo: " + evento.getCodigoPromocional();
        }
        System.out.println(msg);
    }
}
