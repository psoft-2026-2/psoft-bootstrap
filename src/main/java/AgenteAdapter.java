public class AgenteAdapter implements Inscrito {
    private AgenteLogistica agenteLogistica;
    private AgenteRecomendacao agenteRecom;

    public AgenteAdapter(AgenteLogistica agenteLogistica, AgenteRecomendacao agenteRecom) {
        this.agenteLogistica = agenteLogistica;
        this.agenteRecom = agenteRecom;
    }

    @Override
    public void notificaDisponibilidade(Evento e) {
        agenteLogistica.notificaDisponibilidade(e);
    }

    @Override
    public void notificaDesconto(Evento e) {
        agenteRecom.notificaDesconto(e);
    }
}
