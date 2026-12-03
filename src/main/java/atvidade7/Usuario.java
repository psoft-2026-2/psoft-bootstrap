package atvidade7;

public class Usuario  implements  Observador{

    private String nome; 
    private String cpf; 

    

    public Usuario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }



    @Override
    public void atualizar(EventoProduto e) {
        Produto p = e.getProduto();
        if (e.getTipoEvento() == TipoEvento.DISPONIVEL) {
            System.out.println("[Usuário: " + nome + " | CPF: " + cpf + "] "
                    + "O produto '" + p.getNome() + "' está disponível! Acesse: " + p.getLink());
        } else if (e.getTipoEvento() == TipoEvento.PROMOCAO) {
            System.out.println("[Usuário: " + nome + " | CPF: " + cpf + "] "
                    + "Promoção em '" + p.getNome() + "' por R$ " + p.getPreco()
                    + "! Link: " + p.getLink() + " | Cupom: " + e.getCodigoPromocional());
        }
    }
    
}
