public class ObservadorAgenteLogistica extends ObservadorAdapter {
    private String id;
    private Alteracao ultimaAlteracao;

    public ObservadorAgenteLogistica(String id) {
        this.id = id;
    }

    @Override
    public void produtoAlertaLink(Alteracao alteracao) {
        calcularEntrega(alteracao);
    }

    private void calcularEntrega(Alteracao alteracao) {
        this.ultimaAlteracao = alteracao;
    }

    public String getId() {
        return id;
    }

    public Alteracao getUltimaAlteracao() {
        return ultimaAlteracao;
    }
}
