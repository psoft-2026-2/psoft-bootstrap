/**
 * Interface Item (Component do padrao Composite).
 * Tanto um produto individual quanto um kit de produtos sao "Itens",
 * entao os clientes consultam o preco de forma uniforme.
 */
public interface Item {

    double getPreco();
}
