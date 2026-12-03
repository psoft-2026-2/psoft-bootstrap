public class AgenteLogistica implements ObservadorDisponibilidade {

    @Override
    public void aoFicarDisponivel(Produto p) {
        System.out.println("[AgenteLogistica] Produto disponivel: " + p.getNome()
                + ". Calculando melhor opcao de entrega para as regioes:"
                + "\n  - Sudeste: frete gratis acima de R$ 199,00"
                + "\n  - Sul: PAC ou SEDEX conforme cep"
                + "\n  - Nordeste: transportadora parceira"
                + "\n  - Norte: via fluvial/rodoviaria"
                + "\n  - Centro-Oeste: distribuidor regional");
        calcularMelhorEntrega(p);
    }

    private void calcularMelhorEntrega(Produto p) {
        // logica de calculo de melhor entrega por regiao
    }
}
