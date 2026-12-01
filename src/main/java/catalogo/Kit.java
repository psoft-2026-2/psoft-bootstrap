package catalogo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Kit implements Componente {
    private final String nome;
    private final String descricao;
    private final List<Componente> componentes = new ArrayList<>();

    public Kit(String nome, String descricao) {
        this.nome = Objects.requireNonNull(nome, "nome não pode ser nulo");
        this.descricao = Objects.requireNonNull(descricao, "descrição não pode ser nula");
    }

    public void adicionar(Componente componente) {
        Objects.requireNonNull(componente, "componente não pode ser nulo");
        if (componente == this || (componente instanceof Kit kit && kit.contem(this))) {
            throw new IllegalArgumentException("composição cíclica não é permitida");
        }
        componentes.add(componente);
    }

    public boolean remover(Componente componente) {
        return componentes.remove(componente);
    }

    public List<Componente> getComposicao() {
        return Collections.unmodifiableList(componentes);
    }

    @Override
    public double getPreco() {
        return componentes.stream().mapToDouble(Componente::getPreco).sum();
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    private boolean contem(Componente alvo) {
        for (Componente c : componentes) {
            if (c == alvo || (c instanceof Kit kit && kit.contem(alvo))) {
                return true;
            }
        }
        return false;
    }
}
