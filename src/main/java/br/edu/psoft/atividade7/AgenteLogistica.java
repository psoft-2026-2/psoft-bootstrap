package br.edu.psoft.atividade7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public final class AgenteLogistica implements ObservadorDisponibilidade {
    private final List<Regiao> regioes;
    private final Map<Produto, Map<Regiao, ResultadoEntrega>> melhoresEntregas = new LinkedHashMap<>();

    public AgenteLogistica(Collection<Regiao> regioes) {
        Objects.requireNonNull(regioes, "As regiões são obrigatórias.");
        Set<Regiao> regioesUnicas = new LinkedHashSet<>();
        for (Regiao regiao : regioes) {
            regioesUnicas.add(Objects.requireNonNull(regiao, "A região não pode ser nula."));
        }
        this.regioes = Collections.unmodifiableList(new ArrayList<>(regioesUnicas));
    }

    public List<Regiao> getRegioes() {
        return regioes;
    }

    public void monitorar(Produto produto) {
        Produto observado = Objects.requireNonNull(produto, "O produto é obrigatório.");
        observado.registrarObservadorDisponibilidade(this);
        synchronized (this) {
            recalcular(observado);
        }
    }

    @Override
    public synchronized void produtoDisponivel(Produto produto, Oferta oferta) {
        recalcular(produto);
    }

    @Override
    public synchronized void produtoIndisponivel(Produto produto, Oferta oferta) {
        recalcular(produto);
    }

    public synchronized Optional<ResultadoEntrega> melhorEntrega(Produto produto, Regiao regiao) {
        Objects.requireNonNull(produto, "O produto é obrigatório.");
        Objects.requireNonNull(regiao, "A região é obrigatória.");
        Map<Regiao, ResultadoEntrega> porRegiao = melhoresEntregas.get(produto);
        if (porRegiao == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(porRegiao.get(regiao));
    }

    public synchronized Map<Regiao, ResultadoEntrega> melhoresEntregas(Produto produto) {
        Objects.requireNonNull(produto, "O produto é obrigatório.");
        Map<Regiao, ResultadoEntrega> porRegiao = melhoresEntregas.get(produto);
        if (porRegiao == null) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(new LinkedHashMap<>(porRegiao));
    }

    private void recalcular(Produto produto) {
        Map<Regiao, ResultadoEntrega> resultados = new LinkedHashMap<>();
        for (Regiao regiao : regioes) {
            ResultadoEntrega melhor = null;
            for (Oferta oferta : produto.getOfertas()) {
                if (!oferta.isDisponivel()) {
                    continue;
                }
                Optional<OpcaoEntrega> opcao = oferta.getOpcaoEntrega(regiao);
                if (!opcao.isPresent()) {
                    continue;
                }
                ResultadoEntrega candidato = new ResultadoEntrega(oferta, opcao.get());
                if (melhor == null || comparar(candidato, melhor) < 0) {
                    melhor = candidato;
                }
            }
            if (melhor != null) {
                resultados.put(regiao, melhor);
            }
        }

        if (resultados.isEmpty()) {
            melhoresEntregas.remove(produto);
        } else {
            melhoresEntregas.put(produto, resultados);
        }
    }

    private int comparar(ResultadoEntrega primeiro, ResultadoEntrega segundo) {
        int comparacao = primeiro.getOpcaoEntrega().getCustoFrete()
                .compareTo(segundo.getOpcaoEntrega().getCustoFrete());
        if (comparacao != 0) {
            return comparacao;
        }
        comparacao = Integer.compare(
                primeiro.getOpcaoEntrega().getPrazoEmDias(),
                segundo.getOpcaoEntrega().getPrazoEmDias());
        if (comparacao != 0) {
            return comparacao;
        }
        return primeiro.getOferta().getLoja().getNome()
                .compareToIgnoreCase(segundo.getOferta().getLoja().getNome());
    }
}
