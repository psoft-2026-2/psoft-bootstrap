package com.psoft.catalogo;

import com.psoft.catalogo.model.ComposicaoPersonalizada;
import com.psoft.catalogo.model.KitPromocional;
import com.psoft.catalogo.model.ProdutoIndividual;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @Test
    void deveImprimirArvoreDeQualquerProdutoComposto() {
        ProdutoIndividual livro = new ProdutoIndividual(
                "Livro",
                "Livro didático",
                new BigDecimal("100.00")
        );
        ProdutoIndividual caderno = new ProdutoIndividual(
                "Caderno",
                "Caderno de estudos",
                new BigDecimal("30.00")
        );

        ComposicaoPersonalizada composicao = new ComposicaoPersonalizada(
                "Composição externa",
                "Composição personalizada",
                List.of(caderno)
        );

        KitPromocional kit = new KitPromocional("Kit A", "Kit principal");
        kit.adicionar(livro);
        kit.adicionar(composicao);

        String arvore = Main.formatarArvore(kit, "");
        List<String> linhas = arvore.lines().toList();

        assertEquals(4, linhas.size());
        assertTrue(linhas.get(0).startsWith("Kit A - Kit principal - R$ 130.00"));
        assertTrue(linhas.get(1).startsWith("  Livro - Livro didático - R$ 100.00"));
        assertTrue(linhas.get(2).startsWith("  Composição externa"));
        assertTrue(linhas.get(2).contains("R$ 30.00"));
        assertTrue(linhas.get(3).startsWith("    Caderno - Caderno de estudos - R$ 30.00"));
    }
}
