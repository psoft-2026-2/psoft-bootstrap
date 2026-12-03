public class ObservadorDisponibilidade extends ObservadorAdapter {

    private String idProduto;
    private Usuario usuario;

    public ObservadorDisponibilidade(String idProduto, Usuario usuario) {
        this.idProduto = idProduto;
        this.usuario = usuario;
    }

    @Override
    public void produtoAlertaLink(Alteracao alteracao) {
        if (idProduto.equals(alteracao.getIdProduto())) {
            usuario.addAlerta(alteracao);
        }
    }
}
