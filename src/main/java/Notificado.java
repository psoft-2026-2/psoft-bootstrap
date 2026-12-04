public interface Notificado {

    void notificarCliente(String link);

    void notificarClientePromo(String link, String code);

    void notificarAgenteLogistica();

    void notificarAgenteRecomendacao();
}
