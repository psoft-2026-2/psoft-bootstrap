public class Main {
    public static void main(String[] args) {
        Produto produtoA = new Produto("Cafeteira", "Cafeteira elétrica", 249.90, 19.90, false,
                "https://loja.example/cafeteira", "CAFE10", "Eletroportáteis");
        Produto produtoB = new Produto("Mochila", "Mochila de viagem", 159.90, 14.90, false,
                "https://loja.example/mochila", "MOCHILA15", "Acessórios");

        Sistema sistemaA = new Sistema(produtoA);
        Sistema sistemaB = new Sistema(produtoB);

        Usuario usuario1 = new Usuario("Usuário 1", "111.111.111-11");
        Usuario usuario2 = new Usuario("Usuário 2", "222.222.222-22");
        Usuario usuario3 = new Usuario("Usuário 3", "333.333.333-33");
        AgenteLogistica agenteLogistica = new AgenteLogistica();
        AgenteRecomendacao agenteRecomendacao = new AgenteRecomendacao();

        sistemaA.adicionarInterresado(usuario1);
        sistemaA.adicionarInterresado(usuario3);
        sistemaA.adicionarInterresado(agenteLogistica);
        sistemaA.adicionarInterresado(agenteRecomendacao);
        sistemaA.adicionarInterresado(usuario1); // A inscrição repetida não tem efeito.

        sistemaB.adicionarInterresado(usuario2);
        sistemaB.adicionarInterresado(usuario3);
        sistemaB.adicionarInterresado(agenteLogistica);

        System.out.println("1. Disponibilidade do produto A");
        sistemaA.produtoDisponivel();
        System.out.println("   Repetição sem mudança de estado (sem notificações):");
        sistemaA.produtoDisponivel();

        System.out.println("\n2. Promoção do produto A");
        sistemaA.produtoPromocao();

        System.out.println("\n3. Disponibilidade do produto B");
        sistemaB.produtoDisponivel();

        System.out.println("\n4. Promoção do produto B");
        sistemaB.produtoPromocao();

        System.out.println("\n5. Usuário 3 cancela a inscrição no produto A");
        sistemaA.removerInterresado(usuario3);
        System.out.println("   Novo aviso de promoção do produto A:");
        sistemaA.produtoPromocao();
        System.out.println("   Novo aviso de promoção do produto B:");
        sistemaB.produtoPromocao();
    }
}
