public class Main {

//OBS.: Gerei o main com LLM para testes
    public static void main(String[] args) {

        Loja loja = new Loja();

        Usuario ana = new Usuario("Ana");
        Usuario bruno = new Usuario("Bruno");
        AgenteLogistico logistica = new AgenteLogistico();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        // Inscrição dos observadores na loja
        loja.addInteressado(ana);
        loja.addInteressado(bruno);
        loja.addInteressado(logistica);
        loja.addInteressado(recomendacao);

        Produto notebook = new Produto("Notebook", 3500.0, "https://loja.com/notebook", 1010);
        Produto fone = new Produto("Fone Bluetooth", 199.9, "https://loja.com/fone", 2020);

        // Disponibilidade: usuários recebem o link; agente logístico calcula entregas
        loja.prodDisponivel(notebook);
        System.out.println();

        // Promoção: usuários recebem link + código; agente de recomendação atualiza a lista
        loja.prodEmPromocao(fone);
        System.out.println();

        // Bruno deixa de acompanhar
        loja.removeInteressado(bruno);
        System.out.println("(Bruno removeu o alerta)");
        loja.prodEmPromocao(notebook);
        System.out.println();

        System.out.println("Recomendados: " + recomendacao.getRecomendados());
    }
}
