public class MontarKit {
    public void adicionar(Kit kit, Catalogo item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo.");
        }
        // Impede ciclo: um kit dentro dele mesmo ou dentro de um kit que já o contém.
        if (item == kit || (item instanceof Kit && ((Kit) item).contem(kit))) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo.");
        }
        kit.adicionarItem(item);
    }

    public void remover(Kit kit, Catalogo item) {
        kit.removerItem(item);
    }
}