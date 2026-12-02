package com.psoft.monitoramento.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LojaTest {

    @Test
    void deveCriarLojaValida() {
        Loja loja = new Loja("Loja Exemplo");

        assertEquals("Loja Exemplo", loja.getNome());
    }

    @Test
    void deveRejeitarLojaInvalida() {
        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Loja(null)
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Loja("")
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Loja("   ")
                )
        );
    }
}
