package main.java;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Composite: um kit também é um Produto e pode conter produtos individuais
 * ou outros kits.
 */
public class Kit implements Produto {
    private final String nome;
    private final String descricao;
    private final List<Produto> componentes;

    public Kit(String nome, String descricao) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do kit não pode ser vazio.");
        }
        if (descricao == null) {
            throw new IllegalArgumentException("A descrição não pode ser nula.");
        }

        this.nome = nome;
        this.descricao = descricao;
        this.componentes = new ArrayList<>();
    }

    public void adicionar(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Não é possível adicionar um produto nulo.");
        }
        if (produto == this) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo.");
        }
        if (produto instanceof Kit && ((Kit) produto).contemKit(this)) {
            throw new IllegalArgumentException("Essa operação criaria uma composição circular.");
        }
        componentes.add(produto);
    }

    public boolean remover(Produto produto) {
        return componentes.remove(produto);
    }

    public List<Produto> getComponentes() {
        return Collections.unmodifiableList(componentes);
    }

    private boolean contemKit(Kit procurado) {
        if (this == procurado) {
            return true;
        }
        for (Produto componente : componentes) {
            if (componente instanceof Kit && ((Kit) componente).contemKit(procurado)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public double calcularPreco() {
        double total = 0.0;
        for (Produto componente : componentes) {
            total += componente.calcularPreco();
        }
        return total;
    }

    @Override
    public void consultar() {
        consultar(0);
    }

    private void consultar(int nivel) {
        String recuo = "";
        for (int i = 0; i < nivel; i++) {
            recuo += "  ";
        }

        System.out.printf("%sKit: %s | %s | Total: R$ %.2f%n",
                recuo, nome, descricao, calcularPreco());

        for (Produto componente : componentes) {
            if (componente instanceof Kit) {
                ((Kit) componente).consultar(nivel + 1);
            } else {
                System.out.printf("%s  ", recuo);
                componente.consultar();
            }
        }
    }
}
