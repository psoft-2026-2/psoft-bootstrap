public class ObservadorPromocao extends ObservadorAdapter {

    private String idProduto;
    private Usuario usuario;

    public ObservadorPromocao(String idProduto, Usuario usuario) {
        this.idProduto = idProduto;
        this.usuario = usuario;
    }

    @Override
    public void produtoAlertaCodigoPromo(Alteracao alteracao) {
        if (idProduto.equals(alteracao.getIdProduto())) {
            usuario.addAlerta(alteracao);
        }
    }
}
