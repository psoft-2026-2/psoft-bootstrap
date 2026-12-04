/**
 * Classe abstrata (Adapter): implementa ProdutoListener com metodos vazios,
 * para que as subclasses sobrescrevam apenas os eventos que lhes interessam.
 */
public abstract class AlertaAdapter implements ProdutoListener {

    @Override
    public void notificarDisponivel(ProdutoEvent e) {
        // nao faz nada
    }

    @Override
    public void notificarEmPromocao(ProdutoEvent e) {
        // nao faz nada
    }
}