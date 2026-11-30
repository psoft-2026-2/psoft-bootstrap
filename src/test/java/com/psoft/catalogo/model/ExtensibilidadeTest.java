package com.psoft.catalogo.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

        ComposicaoPersonalizada composicao = new ComposicaoPersonalizada(
                "Pacote de cursos",
                "Composição criada fora da implementação padrão de kit",
                List.of(primeiro, segundo)
        );

        KitPromocional kit = new KitPromocional("Kit", "Kit com composição personalizada");
        kit.adicionar(composicao);

        assertEquals(0, new BigDecimal("500.00").compareTo(kit.calcularPreco()));
        assertSame(composicao, kit.getComponentes().get(0));
        assertEquals("Pacote de cursos", kit.getComponentes().get(0).getNome());
        assertEquals(
                "Composição criada fora da implementação padrão de kit",
                kit.getComponentes().get(0).getDescricao()
        );
    }

    @Test
    void composicaoPersonalizadaExpoeComponentesSemPermitirAlteracaoExterna() {
        ProdutoIndividual curso = new ProdutoIndividual(
                "Curso", "Curso", new BigDecimal("100.00"));
        ProdutoIndividual livro = new ProdutoIndividual(
                "Livro", "Livro", new BigDecimal("50.00"));

        ComposicaoPersonalizada composicao = new ComposicaoPersonalizada(
                "Pacote",
                "Pacote de estudos",
                List.of(curso)
        );

        List<Produto> componentes = composicao.getComponentes();

        assertThrows(UnsupportedOperationException.class, () -> componentes.add(livro));
        assertThrows(UnsupportedOperationException.class, () -> componentes.remove(0));
        assertEquals(1, composicao.getComponentes().size());
        assertSame(curso, composicao.getComponentes().get(0));
    }

    @Test
    void deveImpedirCicloEntreKitEComposicaoPersonalizada() {
        KitPromocional kit = new KitPromocional("Kit", "Kit de teste");
        ComposicaoPersonalizada composicao = new ComposicaoPersonalizada(
                "Composição externa",
                "Composição que já contém o kit"
        );

        composicao.adicionar(kit);

        assertThrows(IllegalArgumentException.class, () -> kit.adicionar(composicao));
        assertTrue(kit.getComponentes().isEmpty());
        assertEquals(1, composicao.getComponentes().size());
        assertSame(kit, composicao.getComponentes().get(0));
    }

    @Test
    void deveImpedirCicloIndiretoComDiferentesImplementacoesDeComposto() {
        KitPromocional kitA = new KitPromocional("Kit A", "Kit A");
        ComposicaoPersonalizada composicaoB = new ComposicaoPersonalizada(
                "Composição B",
                "Composição personalizada"
        );
        KitPromocional kitC = new KitPromocional("Kit C", "Kit C");

        kitA.adicionar(composicaoB);
        composicaoB.adicionar(kitC);

        assertThrows(IllegalArgumentException.class, () -> kitC.adicionar(kitA));
        assertTrue(kitC.getComponentes().isEmpty());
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
}
