package com.psoft.catalogo.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KitAninhadoTest {

    @Test
    void deveCalcularPrecoDeKitContendoOutroKit() {
        ProdutoIndividual livro = produto("Livro", "50.00");
        ProdutoIndividual computador = produto("Computador", "2000.00");
        ProdutoIndividual mouse = produto("Mouse", "80.00");
        ProdutoIndividual teclado = produto("Teclado", "120.00");

        KitPromocional kitB = new KitPromocional("Kit B", "Periféricos");
        kitB.adicionar(mouse);
        kitB.adicionar(teclado);

        KitPromocional kitA = new KitPromocional("Kit A", "Kit completo");
        kitA.adicionar(livro);
        kitA.adicionar(computador);
        kitA.adicionar(kitB);

        assertEquals(0, new BigDecimal("200.00").compareTo(kitB.calcularPreco()));
        assertEquals(0, new BigDecimal("2250.00").compareTo(kitA.calcularPreco()));
        assertEquals(3, kitA.getComponentes().size());
        assertSame(kitB, kitA.getComponentes().get(2));
    }

    @Test
    void deveCalcularPrecoEmVariosNiveisDeComposicao() {
        ProdutoIndividual cabo = produto("Cabo", "25.50");
        ProdutoIndividual adaptador = produto("Adaptador", "74.50");

        KitPromocional nivel3 = new KitPromocional("Nível 3", "Acessórios");
        nivel3.adicionar(cabo);
        nivel3.adicionar(adaptador);

        KitPromocional nivel2 = new KitPromocional("Nível 2", "Acessórios e kit");
        nivel2.adicionar(nivel3);
        nivel2.adicionar(produto("Suporte", "100.00"));

        KitPromocional nivel1 = new KitPromocional("Nível 1", "Composição principal");
        nivel1.adicionar(nivel2);
        nivel1.adicionar(produto("Monitor", "900.00"));

        KitPromocional raiz = new KitPromocional("Raiz", "Composição com quatro níveis");
        raiz.adicionar(nivel1);
        raiz.adicionar(produto("Mesa", "300.00"));

        assertEquals(0, new BigDecimal("100.00").compareTo(nivel3.calcularPreco()));
        assertEquals(0, new BigDecimal("200.00").compareTo(nivel2.calcularPreco()));
        assertEquals(0, new BigDecimal("1100.00").compareTo(nivel1.calcularPreco()));
        assertEquals(0, new BigDecimal("1400.00").compareTo(raiz.calcularPreco()));
    }

    @Test
    void deveAtualizarPrecoAposAlterarKitAninhado() {
        ProdutoIndividual mouse = produto("Mouse", "80.00");
        KitPromocional acessorios = new KitPromocional("Acessórios", "Periféricos");
        acessorios.adicionar(mouse);

        KitPromocional principal = new KitPromocional("Principal", "Kit com acessórios");
        principal.adicionar(acessorios);

        assertEquals(0, new BigDecimal("80.00").compareTo(principal.calcularPreco()));

        ProdutoIndividual teclado = produto("Teclado", "120.00");
        acessorios.adicionar(teclado);

        assertEquals(0, new BigDecimal("200.00").compareTo(principal.calcularPreco()));

        acessorios.remover(mouse);

        assertEquals(0, new BigDecimal("120.00").compareTo(principal.calcularPreco()));
    }

    @Test
    void deveImpedirCicloDiretoEntreKits() {
        KitPromocional kitA = new KitPromocional("Kit A", "Kit A");
        KitPromocional kitB = new KitPromocional("Kit B", "Kit B");

        kitA.adicionar(kitB);

        assertThrows(IllegalArgumentException.class, () -> kitB.adicionar(kitA));
        assertTrue(kitB.getComponentes().isEmpty());
    }

    @Test
    void deveImpedirCicloIndiretoEntreKits() {
        KitPromocional kitA = new KitPromocional("Kit A", "Kit A");
        KitPromocional kitB = new KitPromocional("Kit B", "Kit B");
        KitPromocional kitC = new KitPromocional("Kit C", "Kit C");

        kitA.adicionar(kitB);
        kitB.adicionar(kitC);

        assertThrows(IllegalArgumentException.class, () -> kitC.adicionar(kitA));
        assertTrue(kitC.getComponentes().isEmpty());
    }

    private static ProdutoIndividual produto(String nome, String preco) {
        return new ProdutoIndividual(nome, "Descrição de " + nome, new BigDecimal(preco));
    }
}
