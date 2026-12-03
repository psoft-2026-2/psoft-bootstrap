package monitoramento.observadores;

import monitoramento.Produto;
import monitoramento.Oferta;
import monitoramento.Evento;

public interface Observador {

    void atualizar(Produto produto, Oferta oferta, Evento evento);

}
