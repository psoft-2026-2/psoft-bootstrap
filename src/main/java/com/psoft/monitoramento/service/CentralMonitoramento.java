package com.psoft.monitoramento.service;

import com.psoft.monitoramento.model.Oferta;
import com.psoft.monitoramento.model.Produto;
import com.psoft.monitoramento.model.Usuario;
import com.psoft.monitoramento.observer.ObservadorProduto;
import com.psoft.monitoramento.observadores.Alerta;
import com.psoft.monitoramento.observadores.ProdutoMonitorado;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * Coordena o cadastro de produtos, o registro de ofertas e a ligação entre
 * usuários, alertas e observadores globais.
 *
 * <p>A central não implementa monitoramento nem notificação: essas
 * responsabilidades continuam em {@link ProdutoMonitorado} e em seus
 * observadores. Ela apenas monta e mantém essas associações.</p>
 *
 * <p>Como {@link Produto} e {@link Usuario} não sobrescrevem
 * {@code equals}/{@code hashCode}, as associações usam identidade de objeto.
 * Assim, dois produtos com o mesmo nome e categoria permanecem
 * independentes.</p>
 */
public class CentralMonitoramento {

    private final Map<Produto, ProdutoMonitorado> monitoresPorProduto;
    private final List<ProdutoMonitorado> monitoramentos;
    private final List<ObservadorProduto> observadoresGlobais;
    private final List<Alerta> alertas;

    public CentralMonitoramento() {
        this.monitoresPorProduto = new IdentityHashMap<>();
        this.monitoramentos = new ArrayList<>();
        this.observadoresGlobais = new ArrayList<>();
        this.alertas = new ArrayList<>();
    }

    /**
     * Registra um produto e cria seu monitoramento.
     *
     * <p>Se já existirem observadores globais, eles são registrados
     * imediatamente no novo monitor. O mesmo objeto de produto não pode ser
     * registrado duas vezes.</p>
     *
     * @return o monitor criado para o produto
     * @throws IllegalArgumentException se o produto for nulo ou já estiver
     *         cadastrado
     */
    public ProdutoMonitorado registrarProduto(Produto produto) {
        validarProduto(produto);

        if (monitoresPorProduto.containsKey(produto)) {
            throw new IllegalArgumentException(
                    "O produto já está cadastrado na central de monitoramento."
            );
        }

        ProdutoMonitorado monitoramento = new ProdutoMonitorado(produto);

        for (ObservadorProduto observador : observadoresGlobais) {
            monitoramento.registrarObservador(observador);
        }

        monitoresPorProduto.put(produto, monitoramento);
        monitoramentos.add(monitoramento);

        return monitoramento;
    }

    /**
     * Associa uma oferta a um produto previamente cadastrado.
     *
     * <p>A validação de pertencimento e a prevenção de ofertas duplicadas
     * continuam sendo responsabilidade de {@link ProdutoMonitorado}.</p>
     *
     * @throws IllegalArgumentException se a oferta for nula, se o produto não
     *         estiver cadastrado ou se a oferta não pertencer ao produto
     */
    public void adicionarOferta(Produto produto, Oferta oferta) {
        if (oferta == null) {
            throw new IllegalArgumentException(
                    "A oferta deve ser informada."
            );
        }

        ProdutoMonitorado monitoramento = getProdutoMonitorado(produto);
        monitoramento.registrarOferta(oferta);
    }

    /**
     * Registra um observador global.
     *
     * <p>O observador passa a receber eventos de todos os produtos já
     * cadastrados e também dos produtos registrados posteriormente. O
     * registro é idempotente: a mesma referência não é adicionada duas
     * vezes, evitando notificações duplicadas.</p>
     *
     * @return {@code true} se o observador foi adicionado; {@code false} se
     *         ele já estava registrado
     * @throws IllegalArgumentException se o observador for nulo
     */
    public boolean registrarObservadorGlobal(
            ObservadorProduto observador
    ) {
        if (observador == null) {
            throw new IllegalArgumentException(
                    "O observador global deve ser informado."
            );
        }

        if (observadoresGlobais.contains(observador)) {
            return false;
        }

        for (ProdutoMonitorado monitoramento : monitoramentos) {
            monitoramento.registrarObservador(observador);
        }

        observadoresGlobais.add(observador);
        return true;
    }

    /**
     * Cria um alerta para a combinação de usuário e produto.
     *
     * <p>O alerta é registrado no monitoramento correspondente. Chamadas
     * repetidas para o mesmo usuário e produto retornam o alerta já
     * existente, sem criar outro observador.</p>
     *
     * @throws IllegalArgumentException se o usuário for nulo, o produto for
     *         nulo ou o produto não estiver cadastrado
     */
    public Alerta criarAlerta(Usuario usuario, Produto produto) {
        if (usuario == null) {
            throw new IllegalArgumentException(
                    "O usuário do alerta deve ser informado."
            );
        }

        ProdutoMonitorado monitoramento = getProdutoMonitorado(produto);

        Alerta existente = buscarAlerta(usuario, monitoramento);

        if (existente != null) {
            return existente;
        }

        Alerta alerta = new Alerta(usuario, monitoramento);
        monitoramento.registrarObservador(alerta);
        alertas.add(alerta);

        return alerta;
    }

    /**
     * Retorna o monitoramento de um produto cadastrado.
     *
     * @throws IllegalArgumentException se o produto for nulo ou não estiver
     *         cadastrado
     */
    public ProdutoMonitorado getProdutoMonitorado(Produto produto) {
        validarProduto(produto);

        ProdutoMonitorado monitoramento = monitoresPorProduto.get(produto);

        if (monitoramento == null) {
            throw new IllegalArgumentException(
                    "O produto não está cadastrado na central de"
                    + " monitoramento."
            );
        }

        return monitoramento;
    }

    /**
     * Retorna os produtos cadastrados, na ordem de registro.
     */
    public List<Produto> getProdutosMonitorados() {
        List<Produto> produtos = new ArrayList<>();

        for (ProdutoMonitorado monitoramento : monitoramentos) {
            produtos.add(monitoramento.getProduto());
        }

        return List.copyOf(produtos);
    }

    /**
     * Retorna a quantidade de produtos cadastrados.
     */
    public int getQuantidadeProdutosMonitorados() {
        return monitoramentos.size();
    }

    private Alerta buscarAlerta(
            Usuario usuario,
            ProdutoMonitorado monitoramento
    ) {
        for (Alerta alerta : alertas) {
            if (alerta.getUsuario() == usuario
                    && alerta.getProdutoMonitorado() == monitoramento) {
                return alerta;
            }
        }

        return null;
    }

    private static void validarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException(
                    "O produto deve ser informado."
            );
        }
    }

    @Override
    public String toString() {
        return "CentralMonitoramento{"
                + "produtos=" + monitoramentos.size()
                + ", observadoresGlobais=" + observadoresGlobais.size()
                + ", alertas=" + alertas.size()
                + '}';
    }
}
