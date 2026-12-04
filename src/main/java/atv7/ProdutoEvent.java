package atv7;

import java.util.EventObject;
import java.util.Optional;

/** Dados entregues aos observadores quando algo relevante acontece com um produto. */
public class ProdutoEvent extends EventObject {

    private final String linkAcesso;
    private final String codigoPromocional;

    public ProdutoEvent(ProdutoSource produto, String linkAcesso, String codigoPromocional) {
        super(produto);
        this.linkAcesso = linkAcesso;
        this.codigoPromocional = codigoPromocional;
    }

    public ProdutoSource getProduto() {
        return (ProdutoSource) getSource();
    }

    public String getLinkAcesso() {
        return linkAcesso;
    }

    /** Presente apenas em eventos de promoção. */
    public Optional<String> getCodigoPromocional() {
        return Optional.ofNullable(codigoPromocional);
    }
}
