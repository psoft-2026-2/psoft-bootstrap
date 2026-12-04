//Observer abstrato: implementa os dois eventos sem fazer nada,
//assim cada agente sobrescreve apenas o evento que lhe interessa
public abstract class Interessado implements ProdutoListener {

    @Override
    public void prodEmPromocao(Produto p) {
    }

    @Override
    public void prodDisponivel(Produto p) {
    }
}
