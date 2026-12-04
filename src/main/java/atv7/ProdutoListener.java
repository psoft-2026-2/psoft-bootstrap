package atv7;

import java.util.EventListener;

/** Observador: quem quer ser avisado de mudanças relevantes em um produto. */
public interface ProdutoListener extends EventListener {

    void produtoDisponivel(ProdutoEvent evento);

    void produtoEmPromocao(ProdutoEvent evento);
}
