package com.psoft.catalogo;

import com.psoft.catalogo.model.KitPromocional;
import com.psoft.catalogo.model.Produto;
import com.psoft.catalogo.model.ProdutoComposto;
import com.psoft.catalogo.model.ProdutoIndividual;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        Produto livro = new ProdutoIndividual(
                "Livro de Projeto de Software",
                "Livro didático sobre padrões de projeto",
                new BigDecimal("50.00")
        );

        Produto computador = new ProdutoIndividual(
                "Computador",
                "Computador pessoal para uso profissional",
                new BigDecimal("2000.00")
        );

        Produto mouse = new ProdutoIndividual(
                "Mouse",
                "Mouse óptico com conexão USB",
                new BigDecimal("80.00")
        );

        Produto teclado = new ProdutoIndividual(
                "Teclado",
                "Teclado mecânico ABNT2",
                new BigDecimal("120.00")
        );

        KitPromocional kitB = new KitPromocional(
                "Kit B",
                "Periféricos para estação de trabalho"
        );
        kitB.adicionar(mouse);
        kitB.adicionar(teclado);

        KitPromocional kitA = new KitPromocional(
                "Kit A",
                "Kit completo para estudo e trabalho"
        );
        kitA.adicionar(livro);
        kitA.adicionar(computador);
        kitA.adicionar(kitB);

        System.out.println("=== COMPOSIÇÃO DO KIT A ===");
        System.out.print(formatarArvore(kitA, ""));

        System.out.println();
        System.out.println("Preço do Kit B: R$ " + kitB.calcularPreco().toPlainString());
        System.out.println("Preço do Kit A: R$ " + kitA.calcularPreco().toPlainString());

        System.out.println();
        System.out.println("=== REMOVENDO O MOUSE DO KIT B ===");
        kitB.remover(mouse);

        System.out.print(formatarArvore(kitA, ""));
        System.out.println();
        System.out.println("Novo preço do Kit A: R$ " + kitA.calcularPreco().toPlainString());
    }

    static String formatarArvore(Produto produto, String indentacao) {
        StringBuilder arvore = new StringBuilder();

        arvore.append(indentacao)
                .append(produto.getNome())
                .append(" - ")
                .append(produto.getDescricao())
                .append(" - R$ ")
                .append(produto.calcularPreco().toPlainString())
                .append(System.lineSeparator());

        if (produto instanceof ProdutoComposto composto) {
            for (Produto componente : composto.getComponentes()) {
                arvore.append(formatarArvore(componente, indentacao + "  "));
            }
        }

        return arvore.toString();
    }
}
