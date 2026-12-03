package monitoramento.observadores;

import monitoramento.Produto;
import monitoramento.Oferta;
import monitoramento.Evento;
import monitoramento.Usuario;
import monitoramento.Notificacao;

public class Alerta implements Observador {

    private Usuario usuario;

    public Alerta(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public void atualizar(Produto produto, Oferta oferta,
                          Evento evento) {

        String mensagem = "";
        String codigo = null;

        if (evento == Evento.DISPONIBILIDADE_ALTERADA
                && oferta.isDisponivel()) {

            mensagem = "O produto " + produto.getNome()
                    + " esta disponivel na loja "
                    + oferta.getLoja().getNome() + "!";

        } else if (evento == Evento.PROMOCAO) {

            mensagem = "O produto " + produto.getNome()
                    + " entrou em promocao na loja "
                    + oferta.getLoja().getNome() + "!";

            codigo = oferta.getCodigoPromocional();
        }

        if (!mensagem.isEmpty()) {
            enviarAlerta(oferta, mensagem, codigo);
        }
    }

    private void enviarAlerta(Oferta oferta, String mensagem,
                              String codigo) {

        Notificacao notificacao = new Notificacao(
                mensagem,
                oferta.getLinkAcesso(),
                codigo
        );

        notificacao.enviar(usuario);
    }
}
