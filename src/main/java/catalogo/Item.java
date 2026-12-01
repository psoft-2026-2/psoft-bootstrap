package catalogo;

public interface Item {

    String getNome();
    String getDescricao();
    double getPreco();
    void exibir(int nivel);
}