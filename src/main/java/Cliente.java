import java.util.ArrayList;
import java.util.List;

public class Cliente extends NotificadoBase {

    private String nome;
    private List<Produto> alertas;

    public Cliente(String nome) {
        this.nome = nome;
        this.alertas = new ArrayList<>();
    }

    public void cadastrarAlerta(Produto prod) {
        alertas.add(prod);
    }

    @Override
    public void notificarCliente(String link) {
        System.out.println(nome + ", há novidades de produtos: " + link);
    }

    @Override
    public void notificarClientePromo(String link, String code) {
        System.out.println(nome + ", promoção disponível em " + link + " com o código " + code);
    }
}
