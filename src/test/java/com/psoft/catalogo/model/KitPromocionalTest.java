package com.psoft.catalogo.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KitPromocionalTest {

    @Test
    void deveCriarKitVazio() {
        KitPromocional kit = new KitPromocional("Kit vazio", "Kit sem componentes");

        assertEquals("Kit vazio", kit.getNome());
        assertEquals("Kit sem componentes", kit.getDescricao());
        assertTrue(kit.getComponentes().isEmpty());
        assertEquals(0, BigDecimal.ZERO.compareTo(kit.calcularPreco()));
    }

    @Test
    void deveAdicionarProdutosIndividualsECalcularPreco() {
        ProdutoIndividual livro = new ProdutoIndividual(
                "Livro", "Livro didático", new BigDecimal("50.00"));
        ProdutoIndividual computador = new ProdutoIndividual(
                "Computador", "Computador pessoal", new BigDecimal("2000.00"));

        KitPromocional kit = new KitPromocional("Kit", "Livro e computador");
        kit.adicionar(livro);
        kit.adicionar(computador);

        List<Produto> componentes = kit.getComponentes();
        assertEquals(2, componentes.size());
        assertSame(livro, componentes.get(0));
        assertSame(computador, componentes.get(1));
        assertEquals(0, new BigDecimal("2050.00").compareTo(kit.calcularPreco()));
    }

    @Test
    void deveRemoverComponenteEAtualizarPreco() {
        ProdutoIndividual livro = new ProdutoIndividual(
                "Livro", "Livro didático", new BigDecimal("50.00"));
        ProdutoIndividual computador = new ProdutoIndividual(
                "Computador", "Computador pessoal", new BigDecimal("2000.00"));

        KitPromocional kit = new KitPromocional("Kit", "Livro e computador");
        kit.adicionar(livro);
        kit.adicionar(computador);

        kit.remover(computador);

        assertEquals(1, kit.getComponentes().size());
        assertSame(livro, kit.getComponentes().get(0));
        assertEquals(0, new BigDecimal("50.00").compareTo(kit.calcularPreco()));
    }

    @Test
    void deveExporCopiaNaoModificavelDaComposicao() {
        ProdutoIndividual livro = new ProdutoIndividual(
                "Livro", "Livro didático", new BigDecimal("50.00"));
        ProdutoIndividual mouse = new ProdutoIndividual(
                "Mouse", "Mouse óptico", new BigDecimal("80.00"));

        KitPromocional kit = new KitPromocional("Kit", "Kit de teste");
        kit.adicionar(livro);

        List<Produto> componentes = kit.getComponentes();

        assertThrows(UnsupportedOperationException.class, () -> componentes.add(mouse));
        assertThrows(UnsupportedOperationException.class, () -> componentes.remove(0));
        assertEquals(1, kit.getComponentes().size());
        assertSame(livro, kit.getComponentes().get(0));
    }

    @Test
    void deveRejeitarComponenteNulo() {
        KitPromocional kit = new KitPromocional("Kit", "Kit de teste");

        assertThrows(IllegalArgumentException.class, () -> kit.adicionar(null));
        assertThrows(IllegalArgumentException.class, () -> kit.remover(null));
        assertTrue(kit.getComponentes().isEmpty());
    }

    @Test
    void deveRejeitarRemocaoDeComponenteInexistente() {
        ProdutoIndividual livro = new ProdutoIndividual(
                "Livro", "Livro didático", new BigDecimal("50.00"));
        ProdutoIndividual mouse = new ProdutoIndividual(
                "Mouse", "Mouse óptico", new BigDecimal("80.00"));

        KitPromocional kit = new KitPromocional("Kit", "Kit de teste");
        kit.adicionar(livro);

        assertThrows(IllegalArgumentException.class, () -> kit.remover(mouse));
        assertEquals(1, kit.getComponentes().size());
    }

    @Test
    void deveImpedirQueKitContenhaASiMesmo() {
        KitPromocional kit = new KitPromocional("Kit", "Kit de teste");

        assertThrows(IllegalArgumentException.class, () -> kit.adicionar(kit));
        assertTrue(kit.getComponentes().isEmpty());
    }
}
