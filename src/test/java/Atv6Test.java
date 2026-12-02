public class Atv6Test {

    private static int total;
    private static int falhas;

    public static void main(String[] args) {
        executar("criacao e acesso dos produtos", Atv6Test::testProdutos);
        executar("validacao dos produtos", Atv6Test::testValidacaoProdutos);
        executar("estoque do catalogo", Atv6Test::testCatalogo);
        executar("itens do kit", Atv6Test::testKitItens);
        executar("calculo do total do kit", Atv6Test::testCalcTotal);
        executar("kits aninhados em diferentes niveis", Atv6Test::testKitsAninhados);
        executar("erros no calculo: id desconhecido e composicao ciclica", Atv6Test::testErrosCalcTotal);
        executar("toString dos produtos, kit e catalogo", Atv6Test::testToString);

        System.out.println();
        System.out.println("Testes executados: " + total);
        System.out.println("Falhas: " + falhas);
        if (falhas > 0) {
            throw new AssertionError(falhas + " teste(s) falharam");
        }
        System.out.println("Todos os testes passaram.");
    }

    private static void executar(String nome, Runnable teste) {
        total++;
        try {
            teste.run();
            System.out.println("[OK] " + nome);
        } catch (Throwable t) {
            falhas++;
            System.out.println("[FALHA] " + nome + ": " + t);
        }
    }

    private static void testProdutos() {
        Computador computador = new Computador("Notebook", "Notebook 8GB", 3000.0, "MarcaX", "ModeloY", 11);
        assertTrue("Notebook".equals(computador.getNome()), "nome do computador");
        assertTrue("Notebook 8GB".equals(computador.getDescricao()), "descricao do computador");
        assertEquals(3000.0, computador.getPreco(), "preco do computador");
        assertTrue("MarcaX".equals(computador.getMarca()), "marca do computador");
        assertTrue("ModeloY".equals(computador.getModelo()), "modelo do computador");
        assertEquals(11, computador.getId(), "id do computador");

        computador.setPreco(2500.0);
        assertEquals(2500.0, computador.getPreco(), "preco atualizado do computador");
        computador.setMarca("MarcaZ");
        assertTrue("MarcaZ".equals(computador.getMarca()), "marca atualizada");
        computador.setModelo("ModeloW");
        assertTrue("ModeloW".equals(computador.getModelo()), "modelo atualizado");

        Livro livro = new Livro("Java", "Livro de Java", 80.0, "Tecnico", 12);
        assertTrue("Java".equals(livro.getNome()), "nome do livro");
        assertEquals(80.0, livro.getPreco(), "preco do livro");
        assertTrue("Tecnico".equals(livro.getGenero()), "genero do livro");
        assertEquals(12, livro.getId(), "id do livro");

        livro.setGenero("Didatico");
        assertTrue("Didatico".equals(livro.getGenero()), "genero atualizado");

        Acessorio acessorio = new Acessorio("Mouse", "Mouse sem fio", 60.0, 13);
        assertTrue("Mouse".equals(acessorio.getNome()), "nome do acessorio");
        assertEquals(60.0, acessorio.getPreco(), "preco do acessorio");
        assertEquals(13, acessorio.getId(), "id do acessorio");

        acessorio.setNome("Teclado");
        assertTrue("Teclado".equals(acessorio.getNome()), "nome atualizado do acessorio");
    }

    private static void testValidacaoProdutos() {
        assertThrows(IllegalArgumentException.class,
                () -> new Computador(null, "d", 10.0, "m", "mo", 110), "computador com nome nulo");
        assertThrows(IllegalArgumentException.class,
                () -> new Computador(" ", "d", 10.0, "m", "mo", 110), "computador com nome vazio");
        assertThrows(IllegalArgumentException.class,
                () -> new Computador("n", null, 10.0, "m", "mo", 110), "computador com descricao nula");
        assertThrows(IllegalArgumentException.class,
                () -> new Computador("n", "d", -1.0, "m", "mo", 110), "computador com preco negativo");
        assertThrows(IllegalArgumentException.class,
                () -> new Computador("n", "d", Double.NaN, "m", "mo", 110), "computador com preco NaN");
        assertThrows(IllegalArgumentException.class,
                () -> new Computador("n", "d", Double.POSITIVE_INFINITY, "m", "mo", 110), "computador com preco infinito");
        assertThrows(IllegalArgumentException.class,
                () -> new Computador("n", "d", 10.0, null, "mo", 110), "computador com marca nula");
        assertThrows(IllegalArgumentException.class,
                () -> new Computador("n", "d", 10.0, "m", " ", 110), "computador com modelo vazio");
        assertThrows(IllegalArgumentException.class,
                () -> new Computador("n", "d", 10.0, "m", "mo", -1), "computador com id negativo");

        assertThrows(IllegalArgumentException.class,
                () -> new Livro(null, "d", 10.0, "g", 111), "livro com nome nulo");
        assertThrows(IllegalArgumentException.class,
                () -> new Livro("n", " ", 10.0, "g", 111), "livro com descricao vazia");
        assertThrows(IllegalArgumentException.class,
                () -> new Livro("n", "d", -0.5, "g", 111), "livro com preco negativo");
        assertThrows(IllegalArgumentException.class,
                () -> new Livro("n", "d", Double.NEGATIVE_INFINITY, "g", 111), "livro com preco -infinito");
        assertThrows(IllegalArgumentException.class,
                () -> new Livro("n", "d", 10.0, null, 111), "livro com genero nulo");
        assertThrows(IllegalArgumentException.class,
                () -> new Livro("n", "d", 10.0, "g", -2), "livro com id negativo");

        assertThrows(IllegalArgumentException.class,
                () -> new Acessorio("n", "d", Double.NaN, 112), "acessorio com preco NaN");
        assertThrows(IllegalArgumentException.class,
                () -> new Acessorio(" ", "d", 10.0, 112), "acessorio com nome vazio");
        assertThrows(IllegalArgumentException.class,
                () -> new Acessorio("n", null, 10.0, 112), "acessorio com descricao nula");
        assertThrows(IllegalArgumentException.class,
                () -> new Acessorio("n", "d", 10.0, -3), "acessorio com id negativo");

        Computador computador = new Computador("Pc", "desc", 10.0, "m", "mo", 113);
        assertThrows(IllegalArgumentException.class, () -> computador.setNome(null), "setNome nulo");
        assertThrows(IllegalArgumentException.class, () -> computador.setPreco(-1.0), "setPreco negativo");
        assertThrows(IllegalArgumentException.class, () -> computador.setId(-1), "setId negativo");

        assertThrows(IllegalArgumentException.class, () -> new Kit(-1, 0.0), "kit com id negativo");
        assertThrows(IllegalArgumentException.class, () -> new Kit(900, -0.1), "kit com desconto negativo");
        assertThrows(IllegalArgumentException.class, () -> new Kit(901, 1.1), "kit com desconto acima de 1");
        assertThrows(IllegalArgumentException.class, () -> new Kit(902, Double.NaN), "kit com desconto NaN");

        Kit kit = new Kit(903, 0.0);
        assertThrows(IllegalArgumentException.class, () -> kit.setDesconto(2.0), "setDesconto acima de 1");
        assertThrows(IllegalArgumentException.class, () -> kit.addItem(-1, 1), "addItem com id negativo");
        assertThrows(IllegalArgumentException.class, () -> kit.addItem(1, 0), "addItem com qtde zero");
        assertThrows(IllegalArgumentException.class, () -> kit.removeItem(1, -1), "removeItem com qtde negativa");
    }

    private static void testCatalogo() {
        Catalogo catalogo = new Catalogo();
        assertTrue(catalogo.getEstoque().isEmpty(), "estoque deve iniciar vazio");

        assertTrue(catalogo.addEstoque(21, 3), "addEstoque deve retornar true");
        assertEquals(3, catalogo.getEstoque().size(), "estoque com 3 unidades");
        assertTrue(catalogo.addEstoque(22, 1), "add de outro id deve retornar true");
        assertEquals(4, catalogo.getEstoque().size(), "estoque com 4 unidades");

        assertTrue(catalogo.removeEstoque(21, 2), "remove parcial deve retornar true");
        assertEquals(2, catalogo.getEstoque().size(), "estoque com 2 unidades restantes");
        assertTrue(!catalogo.removeEstoque(21, 5), "remove alem do disponivel deve retornar false");
        assertTrue(!catalogo.removeEstoque(23, 1), "remove de id ausente deve retornar false");
        assertTrue(catalogo.removeEstoque(21, 1), "remove ultima unidade deve retornar true");
        assertTrue(!catalogo.removeEstoque(21, 1), "remove de id esgotado deve retornar false");

        assertThrows(IllegalArgumentException.class,
                () -> catalogo.addEstoque(-1, 1), "addEstoque com id negativo");
        assertThrows(IllegalArgumentException.class,
                () -> catalogo.addEstoque(21, 0), "addEstoque com qtde zero");
        assertThrows(IllegalArgumentException.class,
                () -> catalogo.removeEstoque(21, 0), "removeEstoque com qtde zero");

        catalogo.getEstoque().clear();
        assertEquals(1, catalogo.getEstoque().size(), "getEstoque deve retornar copia");
    }

    private static void testKitItens() {
        new Computador("Pc", "desc", 100.0, "m", "mo", 31);
        new Acessorio("Mouse", "desc", 50.0, 32);

        Kit kit = new Kit(301, 0.0);
        assertTrue(kit.getItens().isEmpty(), "kit deve iniciar vazio");
        assertEquals(0.0, kit.getDesconto(), "desconto inicial");

        assertTrue(kit.addItem(31, 2), "addItem deve retornar true");
        assertTrue(kit.addItem(32, 1), "addItem de outro id deve retornar true");
        assertEquals(3, kit.getItens().size(), "kit com 3 itens");

        assertTrue(kit.removeItem(31, 1), "remove parcial deve retornar true");
        assertEquals(2, kit.getItens().size(), "kit com 2 itens restantes");
        assertTrue(!kit.removeItem(31, 5), "remove alem do disponivel deve retornar false");
        assertTrue(!kit.removeItem(33, 1), "remove de id ausente deve retornar false");

        kit.setDesconto(0.2);
        assertEquals(0.2, kit.getDesconto(), "desconto atualizado");

        kit.getItens().clear();
        assertEquals(2, kit.getItens().size(), "getItens deve retornar copia");
    }

    private static void testCalcTotal() {
        new Computador("Pc", "desc", 100.0, "m", "mo", 41);
        new Acessorio("Mouse", "desc", 50.0, 42);

        Kit semDesconto = new Kit(401, 0.0);
        semDesconto.addItem(41, 1);
        semDesconto.addItem(42, 2);
        assertEquals(200.0, semDesconto.calcTotal(), "soma sem desconto");

        Kit comDesconto = new Kit(402, 0.1);
        comDesconto.addItem(41, 1);
        comDesconto.addItem(42, 2);
        assertEquals(180.0, comDesconto.calcTotal(), "soma com 10% de desconto");

        Kit vazio = new Kit(403, 0.0);
        assertEquals(0.0, vazio.calcTotal(), "kit vazio totaliza zero");

        Kit tudoGratis = new Kit(404, 1.0);
        tudoGratis.addItem(41, 1);
        assertEquals(0.0, tudoGratis.calcTotal(), "desconto total zera o preco");
    }

    private static void testKitsAninhados() {
        new Livro("Java", "desc", 100.0, "Tecnico", 51);
        new Acessorio("Cabo", "desc", 50.0, 52);

        Kit interno = new Kit(501, 0.0);
        interno.addItem(51, 1);
        interno.addItem(52, 1);
        assertEquals(150.0, interno.calcTotal(), "total do kit interno");

        Kit externo = new Kit(502, 0.2);
        externo.addItem(501, 1);
        externo.addItem(51, 1);
        assertEquals(200.0, externo.calcTotal(), "total do kit externo com interno");

        new Acessorio("Fone", "desc", 30.0, 53);
        Kit sensivel = new Kit(503, 0.0);
        sensivel.addItem(53, 2);
        assertEquals(60.0, sensivel.calcTotal(), "total antes da atualizacao do preco");
    }

    private static void testErrosCalcTotal() {
        Kit desconhecido = new Kit(601, 0.0);
        desconhecido.addItem(999, 1);
        assertThrows(IllegalArgumentException.class,
                desconhecido::calcTotal, "id nao cadastrado deve falhar no calculo");

        Kit autoReferencia = new Kit(602, 0.0);
        autoReferencia.addItem(602, 1);
        assertThrows(IllegalStateException.class,
                autoReferencia::calcTotal, "kit contendo a si mesmo deve falhar");

        Kit cicloA = new Kit(603, 0.0);
        Kit cicloB = new Kit(604, 0.0);
        cicloA.addItem(604, 1);
        cicloB.addItem(603, 1);
        assertThrows(IllegalStateException.class,
                cicloA::calcTotal, "composicao ciclica indireta deve falhar");
    }

    private static void testToString() {
        Computador computador = new Computador("Notebook", "desc", 10.0, "m", "mo", 71);
        assertTrue(computador.toString().contains("Notebook"), "toString do computador");

        Livro livro = new Livro("Java", "desc", 10.0, "Tecnico", 72);
        assertTrue(livro.toString().contains("Java"), "toString do livro");

        Acessorio acessorio = new Acessorio("Mouse", "desc", 10.0, 73);
        assertTrue(acessorio.toString().contains("Mouse"), "toString do acessorio");

        Kit kit = new Kit(701, 0.15);
        kit.addItem(71, 1);
        assertTrue(kit.toString().contains("701"), "toString do kit deve mostrar o id");
        assertTrue(kit.toString().contains("0.15"), "toString do kit deve mostrar o desconto");

        Catalogo catalogo = new Catalogo();
        catalogo.addEstoque(71, 1);
        assertTrue(catalogo.toString().contains("71"), "toString do catalogo deve mostrar o estoque");
    }

    private static void assertTrue(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
    }

    private static void assertEquals(double esperado, double obtido, String mensagem) {
        if (Math.abs(esperado - obtido) > 1e-9) {
            throw new AssertionError(mensagem + ": esperado " + esperado + ", obtido " + obtido);
        }
    }

    private static void assertEquals(int esperado, int obtido, String mensagem) {
        if (esperado != obtido) {
            throw new AssertionError(mensagem + ": esperado " + esperado + ", obtido " + obtido);
        }
    }

    private static void assertThrows(Class<? extends Throwable> tipo, Runnable acao, String mensagem) {
        try {
            acao.run();
        } catch (Throwable t) {
            if (tipo.isInstance(t)) {
                return;
            }
            throw new AssertionError(mensagem + ": lancou " + t.getClass().getSimpleName()
                    + " em vez de " + tipo.getSimpleName());
        }
        throw new AssertionError(mensagem + ": nenhuma excecao foi lancada");
    }
}
