package atv7;

import java.util.EventListener;

public interface ProdutoListener extends EventListener {

    void produtoDisponivel(ProdutoEvent e);

    void produtoEmPromocao(ProdutoEvent e);
}
