import java.util.Objects;

public abstract class ProdutoAdapter implements Interessado {

    @Override
    public void notificarDisponibilidade(ProdutoEvent event) {
        Objects.requireNonNull(event, "Evento nao pode ser nulo");
        // Implementacao minima: subclasses especializadas sobrescrevem quando necessario.
    }

    @Override
    public void notificarPromocao(ProdutoEvent event) {
        Objects.requireNonNull(event, "Evento nao pode ser nulo");
        // Implementacao minima: subclasses especializadas sobrescrevem quando necessario.
    }
}
