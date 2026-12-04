import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Produto {
    private String nome;
    private BigDecimal preco;
    private String link;
    private String codigoPromocional;
    private int estoque;
    private String categoria;
    private List<Interessado> interessados;

    public Produto(String nome, BigDecimal preco, String link, String codigoPromocional, int estoque) {
        this(nome, preco, link, codigoPromocional, estoque, null);
    }

    public Produto(String nome, BigDecimal preco, String link, String codigoPromocional, int estoque,
                   String categoria) {
        this.nome = validarTexto(nome, "Nome nao pode ser nulo ou vazio");
        this.preco = validarPreco(preco);
        this.link = validarTexto(link, "Link nao pode ser nulo ou vazio");
        this.codigoPromocional = validarCodigoOpcional(codigoPromocional);
        this.estoque = validarEstoque(estoque);
        this.categoria = validarCategoriaOpcional(categoria);
        this.interessados = new ArrayList<>();
    }

    public String getLink() {
        return link;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    public String getCategoria() {
        return categoria;
    }

    public boolean estaDisponivel() {
        return estoque > 0;
    }

    public List<Interessado> listarInteressados() {
        return Collections.unmodifiableList(interessados);
    }

    public void adicionarInteressado(Interessado interessado) {
        Objects.requireNonNull(interessado, "Interessado nao pode ser nulo");
        if (!interessados.contains(interessado)) {
            interessados.add(interessado);
        }
    }

    public boolean removerInteressado(Interessado interessado) {
        Objects.requireNonNull(interessado, "Interessado nao pode ser nulo");
        return interessados.remove(interessado);
    }

    public void atualizarEstoque(int novoEstoque) {
        atualizarEstoque(novoEstoque, null);
    }

    public void atualizarEstoque(int novoEstoque, String regiao) {
        int estoqueAnterior = estoque;
        this.estoque = validarEstoque(novoEstoque);
        if (estoqueAnterior <= 0 && this.estoque > 0) {
            notificarDisponibilidade(regiao);
        }
    }

    public void atualizarPreco(BigDecimal novoPreco) {
        this.preco = validarPreco(novoPreco);
    }

    public void atualizarLink(String novoLink) {
        this.link = validarTexto(novoLink, "Link nao pode ser nulo ou vazio");
    }

    public void atualizarCategoria(String categoria) {
        this.categoria = validarCategoriaOpcional(categoria);
    }

    public void aplicarPromocao(String codigoPromocional) {
        this.codigoPromocional = validarTexto(codigoPromocional,
                "Codigo promocional nao pode ser nulo ou vazio");
        notificarPromocao();
    }

    public void encerrarPromocao() {
        this.codigoPromocional = null;
    }

    public void notificarDisponibilidade() {
        notificarDisponibilidade(null);
    }

    public void notificarDisponibilidade(String regiao) {
        if (!estaDisponivel()) {
            throw new IllegalStateException("Produto sem estoque nao pode ser notificado como disponivel");
        }
        ProdutoEvent event = new ProdutoEvent(this, link, codigoPromocional, regiao);
        for (Interessado interessado : interessados) {
            interessado.notificarDisponibilidade(event);
        }
    }

    public void notificarPromocao() {
        notificarPromocao(null);
    }

    public void notificarPromocao(String regiao) {
        if (codigoPromocional == null || codigoPromocional.isBlank()) {
            throw new IllegalStateException("Produto sem codigo promocional nao pode notificar promocao");
        }
        ProdutoEvent event = new ProdutoEvent(this, link, codigoPromocional, regiao);
        for (Interessado interessado : interessados) {
            interessado.notificarPromocao(event);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Produto)) {
            return false;
        }
        Produto other = (Produto) obj;
        return Objects.equals(nome, other.nome) && Objects.equals(link, other.link);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, link);
    }

    private static String validarTexto(String valor, String mensagem) {
        Objects.requireNonNull(valor, mensagem);
        if (valor.isBlank()) {
            throw new IllegalArgumentException(mensagem);
        }
        return valor;
    }

    private static BigDecimal validarPreco(BigDecimal preco) {
        Objects.requireNonNull(preco, "Preco nao pode ser nulo");
        if (preco.signum() < 0) {
            throw new IllegalArgumentException("Preco nao pode ser negativo");
        }
        return preco;
    }

    private static int validarEstoque(int estoque) {
        if (estoque < 0) {
            throw new IllegalArgumentException("Estoque nao pode ser negativo");
        }
        return estoque;
    }

    private static String validarCodigoOpcional(String codigoPromocional) {
        if (codigoPromocional == null) {
            return null;
        }
        if (codigoPromocional.isBlank()) {
            throw new IllegalArgumentException("Codigo promocional nao pode ser vazio");
        }
        return codigoPromocional;
    }

    private static String validarCategoriaOpcional(String categoria) {
        if (categoria == null) {
            return null;
        }
        if (categoria.isBlank()) {
            throw new IllegalArgumentException("Categoria nao pode ser vazia");
        }
        return categoria;
    }
}
