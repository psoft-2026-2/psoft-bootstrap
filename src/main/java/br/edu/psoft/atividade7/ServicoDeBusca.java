package br.edu.psoft.atividade7;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public final class ServicoDeBusca {
    private final Map<String, Produto> produtos = new LinkedHashMap<>();

    public synchronized void registrarProduto(Produto produto) {
        Produto novoProduto = Objects.requireNonNull(produto, "O produto é obrigatório.");
        Produto existente = produtos.get(novoProduto.getId());
        if (existente != null && existente != novoProduto) {
            throw new IllegalArgumentException(
                    "Já existe um produto com o identificador " + novoProduto.getId() + ".");
        }
        produtos.put(novoProduto.getId(), novoProduto);
    }

    public List<Oferta> pesquisar(String termo, Regiao regiao) {
        if (termo == null || termo.trim().isEmpty()) {
            throw new IllegalArgumentException("O termo de pesquisa é obrigatório.");
        }
        Objects.requireNonNull(regiao, "A região de entrega é obrigatória.");

        String consulta = termo.trim().toLowerCase(Locale.ROOT);
        List<Produto> snapshot;
        synchronized (this) {
            snapshot = new ArrayList<>(produtos.values());
        }

        List<Oferta> encontradas = new ArrayList<>();
        for (Produto produto : snapshot) {
            if (produto.getNome().toLowerCase(Locale.ROOT).contains(consulta)
                    || produto.getCategoria().getNome().toLowerCase(Locale.ROOT).contains(consulta)) {
                encontradas.addAll(produto.getOfertas());
            }
        }
        ordenar(encontradas, regiao);
        return Collections.unmodifiableList(encontradas);
    }

    public List<Oferta> ofertasDoProduto(Produto produto, Regiao regiao) {
        Produto registrado = exigirProdutoRegistrado(produto);
        Objects.requireNonNull(regiao, "A região de entrega é obrigatória.");
        List<Oferta> ofertas = new ArrayList<>(registrado.getOfertas());
        ordenar(ofertas, regiao);
        return Collections.unmodifiableList(ofertas);
    }

    public Optional<Oferta> melhorOferta(Produto produto, Regiao regiao) {
        for (Oferta oferta : ofertasDoProduto(produto, regiao)) {
            if (oferta.isDisponivel() && oferta.getOpcaoEntrega(regiao).isPresent()) {
                return Optional.of(oferta);
            }
        }
        return Optional.empty();
    }

    public synchronized List<Produto> getProdutos() {
        return Collections.unmodifiableList(new ArrayList<>(produtos.values()));
    }

    private synchronized Produto exigirProdutoRegistrado(Produto produto) {
        Produto informado = Objects.requireNonNull(produto, "O produto é obrigatório.");
        Produto registrado = produtos.get(informado.getId());
        if (registrado != informado) {
            throw new IllegalArgumentException("O produto não está registrado neste catálogo.");
        }
        return registrado;
    }

    private void ordenar(List<Oferta> ofertas, Regiao regiao) {
        ofertas.sort((primeira, segunda) -> comparar(primeira, segunda, regiao));
    }

    private int comparar(Oferta primeira, Oferta segunda, Regiao regiao) {
        int comparacao = Boolean.compare(segunda.isDisponivel(), primeira.isDisponivel());
        if (comparacao != 0) {
            return comparacao;
        }

        Optional<OpcaoEntrega> opcaoPrimeira = primeira.getOpcaoEntrega(regiao);
        Optional<OpcaoEntrega> opcaoSegunda = segunda.getOpcaoEntrega(regiao);
        comparacao = Boolean.compare(opcaoSegunda.isPresent(), opcaoPrimeira.isPresent());
        if (comparacao != 0) {
            return comparacao;
        }

        BigDecimal totalPrimeira = custoTotal(primeira, opcaoPrimeira);
        BigDecimal totalSegunda = custoTotal(segunda, opcaoSegunda);
        comparacao = compararNulosPorUltimo(totalPrimeira, totalSegunda);
        if (comparacao != 0) {
            return comparacao;
        }

        Integer prazoPrimeira = opcaoPrimeira.isPresent()
                ? opcaoPrimeira.get().getPrazoEmDias() : null;
        Integer prazoSegunda = opcaoSegunda.isPresent()
                ? opcaoSegunda.get().getPrazoEmDias() : null;
        comparacao = compararNulosPorUltimo(prazoPrimeira, prazoSegunda);
        if (comparacao != 0) {
            return comparacao;
        }

        comparacao = primeira.getLoja().getNome()
                .compareToIgnoreCase(segunda.getLoja().getNome());
        if (comparacao != 0) {
            return comparacao;
        }
        return primeira.getProduto().getNome()
                .compareToIgnoreCase(segunda.getProduto().getNome());
    }

    private BigDecimal custoTotal(Oferta oferta, Optional<OpcaoEntrega> opcao) {
        if (!opcao.isPresent()) {
            return null;
        }
        return oferta.getPreco().add(opcao.get().getCustoFrete());
    }

    private <T extends Comparable<? super T>> int compararNulosPorUltimo(T primeiro, T segundo) {
        if (primeiro == null && segundo == null) {
            return 0;
        }
        if (primeiro == null) {
            return 1;
        }
        if (segundo == null) {
            return -1;
        }
        return primeiro.compareTo(segundo);
    }
}
