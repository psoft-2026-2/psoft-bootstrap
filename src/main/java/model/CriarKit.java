import java.util.List;

public class CriarKit {
    private List<Catalogo> catalogo;

    public CriarKit(List<Catalogo> catalogo) {
        this.catalogo = catalogo;
    }

    // Valida os dados, cria o kit e já o registra no catálogo da loja.
    public Kit criar(String nome, String descricao) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        Kit kit = new Kit(nome, descricao);
        catalogo.add(kit);
        return kit;
    }
}