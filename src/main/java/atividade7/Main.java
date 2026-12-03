package atividade7;

public class Main {

    public static void main(String[] args) {
        Usuario erick = new Usuario("Erick", "erick@ufcg.edu.br");
        Usuario ana = new Usuario("Ana", "ana@ufcg.edu.br");

        Produto notebook = new Produto("Notebook Gamer", "https://loja.com/notebook-gamer");
        Produto mouse = new Produto("Mouse Sem Fio", "https://loja.com/mouse-sem-fio");

        AgenteLogistica logistica = new AgenteLogistica();
        logistica.adicionarRegiao("Paraiba");
        logistica.adicionarRegiao("Pernambuco");

        AgenteRecomendacao recomendacao = new AgenteRecomendacao();
        recomendacao.adicionarCategoria("Eletronicos");
        recomendacao.adicionarCategoria("Games");

        notebook.registrar(logistica, TipoEvento.DISPONIVEL);
        notebook.registrar(recomendacao, TipoEvento.PROMOCAO);

        AlertaDisponivel alertaErickNotebook = erick.criarAlertaDisponivel(notebook);
        AlertaPromocao promocaoErickNotebook = erick.criarAlertaPromocao(notebook);
        erick.criarAlertaPromocao(mouse);

        ana.criarAlertaDisponivel(notebook);
        ana.criarAlertaDisponivel(mouse);
        ana.criarAlertaPromocao(mouse);

        System.out.println("Alertas de disponibilidade do " + erick.getNome() + ": " + erick.getAlertasDisponiveis().size()
                + " | " + ana.getNome() + ": " + ana.getAlertasDisponiveis().size());

        System.out.println();
        System.out.println("=== Notebook marcado como disponivel ===");
        notebook.marcarDisponivel();

        System.out.println();
        System.out.println("=== Notebook entra em promocao ===");
        notebook.iniciarPromocao("GAMER20");

        System.out.println();
        System.out.println("=== Mouse entra em promocao ===");
        mouse.iniciarPromocao("MOUSE10");

        System.out.println();
        System.out.println("=== Erick remove seu alerta de disponibilidade do notebook ===");
        erick.removerAlerta(alertaErickNotebook);
        notebook.marcarDisponivel();
        mouse.marcarDisponivel();

        System.out.println();
        System.out.println("=== Erick remove seu alerta de promocao do notebook ===");
        erick.removerAlerta(promocaoErickNotebook);
        notebook.iniciarPromocao("GAMER30");

        System.out.println();
        System.out.println("=== Estado final ===");
        System.out.println("Disponiveis: " + notebook.isDisponivel() + ", " + mouse.isDisponivel());
        System.out.println("Opcoes de entrega: " + logistica.getOpcoesEntrega());
        System.out.println("Recomendados: " + recomendacao.getRecomendados());
    }
}
