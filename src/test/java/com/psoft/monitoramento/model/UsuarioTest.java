package com.psoft.monitoramento.model;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UsuarioTest {

    @Test
    void deveCriarUsuarioValido() {
        Usuario usuario = new Usuario("Maria");

        assertEquals("Maria", usuario.getNome());
        assertEquals(0, usuario.getNotificacoes().size());
    }

    @Test
    void deveRejeitarNomeInvalido() {
        List<String> nomesInvalidos = List.of("", "   ");

        for (String nome : nomesInvalidos) {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new Usuario(nome)
            );
        }

        assertThrows(
                IllegalArgumentException.class,
                () -> new Usuario(null)
        );
    }

    @Test
    void deveReceberNotificacaoValida() {
        Usuario usuario = new Usuario("Maria");
        Notificacao notificacao = criarNotificacao("Notebook");

        usuario.receberNotificacao(notificacao);

        assertEquals(1, usuario.getNotificacoes().size());
        assertSame(notificacao, usuario.getNotificacoes().get(0));
    }

    @Test
    void deveRejeitarNotificacaoNula() {
        Usuario usuario = new Usuario("Maria");

        assertThrows(
                IllegalArgumentException.class,
                () -> usuario.receberNotificacao(null)
        );
    }

    @Test
    void deveConsultarHistoricoSemPermitirModificacaoExterna() {
        Usuario usuario = new Usuario("Maria");
        usuario.receberNotificacao(criarNotificacao("Notebook"));

        List<Notificacao> notificacoes = usuario.getNotificacoes();

        assertThrows(
                UnsupportedOperationException.class,
                () -> notificacoes.add(criarNotificacao("Mouse"))
        );
        assertThrows(
                UnsupportedOperationException.class,
                notificacoes::clear
        );
        assertEquals(1, usuario.getNotificacoes().size());
    }

    @Test
    void devePreservarVariasNotificacoes() {
        Usuario usuario = new Usuario("Maria");
        Notificacao primeira = criarNotificacao("Notebook");
        Notificacao segunda = criarNotificacao("Mouse");

        usuario.receberNotificacao(primeira);
        usuario.receberNotificacao(segunda);

        List<Notificacao> notificacoes = usuario.getNotificacoes();

        assertEquals(2, notificacoes.size());
        assertSame(primeira, notificacoes.get(0));
        assertSame(segunda, notificacoes.get(1));
    }

    private static Notificacao criarNotificacao(String nomeProduto) {
        return new Notificacao(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                nomeProduto,
                "Eletrônicos",
                "Loja Exemplo",
                new BigDecimal("100.00"),
                "https://loja.exemplo.com/produtos/notebook",
                null
        );
    }
}
