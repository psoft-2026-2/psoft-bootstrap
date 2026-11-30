package com.psoft.catalogo.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ExtensibilidadeTest {

    @Test
    void novoProdutoComRegraPropriaPodeSerUsadoEmKit() {
        Produto produtoComTaxa = new ProdutoComTaxa(
                "Assinatura",
                "Acesso anual ao catálogo",
                new BigDecimal("100.00"),
                new BigDecimal("15.00")
        );

        KitPromocional kit = new KitPromocional("Kit digital", "Produto digital e livro");
        kit.adicionar(produtoComTaxa);
        kit.adicionar(new ProdutoIndividual(
                "Livro",
                "Livro didático",
                new BigDecimal("50.00")
        ));

        assertEquals(0, new BigDecimal("165.00").compareTo(kit.calcularPreco()));
        assertSame(produtoComTaxa, kit.getComponentes().get(0));
        assertEquals("Assinatura", kit.getComponentes().get(0).getNome());
        assertEquals(
                "Acesso anual ao catálogo",
                kit.getComponentes().get(0).getDescricao()
        );
    }

    @Test
    void novaComposicaoPodeSerUsadaSemAlterarAsOperacoesGenericas() {
        ProdutoIndividual primeiro = new ProdutoIndividual(
                "Curso A", "Curso A", new BigDecimal("200.00"));
        ProdutoIndividual segundo = new ProdutoIndividual(
                "Curso B", "Curso B", new BigDecimal("300.00"));

        Produto composicao = new ComposicaoPersonalizada(
                "Pacote de cursos",
                "Composição criada fora da implementação padrão de kit",
                List.of(primeiro, segundo)
        );

        KitPromocional kit = new KitPromocional("Kit", "Kit com composição personalizada");
        kit.adicionar(composicao);

        assertEquals(0, new BigDecimal("500.00").compareTo(kit.calcularPreco()));
        assertEquals("Pacote de cursos", kit.getComponentes().get(0).getNome());
        assertEquals(
                "Composição criada fora da implementação padrão de kit",
                kit.getComponentes().get(0).getDescricao()
        );
    }

    private static final class ProdutoComTaxa implements Produto {

        private final String nome;
        private final String descricao;
        private final BigDecimal precoBase;
        private final BigDecimal taxa;

        private ProdutoComTaxa(
                String nome,
                String descricao,
                BigDecimal precoBase,
                BigDecimal taxa
        ) {
            this.nome = nome;
            this.descricao = descricao;
            this.precoBase = precoBase;
            this.taxa = taxa;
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
        public BigDecimal calcularPreco() {
            return precoBase.add(taxa);
        }
    }

    private static final class ComposicaoPersonalizada implements Produto {

        private final String nome;
        private final String descricao;
        private final List<Produto> itens;

        private ComposicaoPersonalizada(
                String nome,
                String descricao,
                List<Produto> itens
        ) {
            this.nome = nome;
            this.descricao = descricao;
            this.itens = List.copyOf(itens);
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
        public BigDecimal calcularPreco() {
            BigDecimal total = BigDecimal.ZERO;

            for (Produto item : itens) {
                total = total.add(item.calcularPreco());
            }

            return total;
        }
    }
}
