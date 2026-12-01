import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class Kit implements Item {

    private final String id;
    private final String nome;
    private final String descricao;
    private final Map<String, Item> conteudo;

    public Kit(String id, String nome, String descricao) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("O ID deve ser informado.");
        }

        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.conteudo = new LinkedHashMap<>();
    }

    public boolean adicionarItem(Item item) {
        Objects.requireNonNull(item, "O item não pode ser nulo.");
        if (item == this
                || (item instanceof Kit && ((Kit) item).contem(this))) {
            throw new IllegalArgumentException(
                    "Não é possível criar uma composição circular."
            );
        }

        return conteudo.putIfAbsent(item.getId(), item) == null;
    }

    public boolean removerItem(String id) {
        return conteudo.remove(id) != null;
    }

    private boolean contem(Item procurado) {
        for (Item item : conteudo.values()) {
            if (item == procurado) {
                return true;
            }

            if (item instanceof Kit && ((Kit) item).contem(procurado)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public double calcularPreco() {
        double total = 0;

        for (Item item : conteudo.values()) {
            total += item.calcularPreco();
        }

        return total;
    }

    @Override
    public String consultarInformacoes() {
        StringBuilder informacoes = new StringBuilder();

        informacoes.append(String.format(
                "Kit: %s | ID: %s%nDescrição: %s%nPreço total: R$ %.2f%nComposição:",
                nome, id, descricao, calcularPreco()
        ));

        if (conteudo.isEmpty()) {
            informacoes.append("\n  Kit vazio.");
        }

        for (Item item : conteudo.values()) {
            String detalhes = item.consultarInformacoes()
                    .replace("\n", "\n  ");

            informacoes.append("\n  ").append(detalhes);
        }

        return informacoes.toString();
    }
}
