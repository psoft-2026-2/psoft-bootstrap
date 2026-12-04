import java.util.Objects;

public class AgentLogistico extends ProdutoAdapter {
    private Produto produto;
    private String regiao;

    @Override
    public void notificarDisponibilidade(ProdutoEvent event) {
        Objects.requireNonNull(event, "Evento nao pode ser nulo");
        this.produto = event.getProduto();
        this.regiao = event.getRegiao();
        System.out.println("AgentLogistico: " + calculaEntrega());
    }

    public String calculaEntrega() {
        if (produto == null) {
            return "Nenhum produto disponivel para calculo de entrega";
        }
        if (regiao == null || regiao.isBlank()) {
            return "Regiao nao informada para o produto " + produto.getNome();
        }
        return "Melhor opcao de entrega para " + produto.getNome() + " na regiao " + regiao;
    }
}
