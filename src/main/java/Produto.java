import java.util.ArrayList;
import java.util.List;

public class Produto {
    private Long id;
    private String descricao;
    private Double preco;
    private Double frete;
    private boolean disponibilidade;
    private String link;

    private List<Listener> interessadosPromocao;
    private List<Listener> interessadosDisponibilidade;

    public Produto(Long id,  String descricao, Double preco, Double frete, boolean disponibilidade, String link){
         this.id = id;
         this.descricao = descricao;
         this.preco = preco;
         this.frete = frete;
         this.disponibilidade = disponibilidade;
         this.link = link;
         this.interessadosPromocao = new ArrayList<>();
         this.interessadosDisponibilidade = new ArrayList<>();
    }

    public Long getId(){
        return this.id;
    }

    public void addInteressadoPromocao(Listener interessado){
        if (interessadosPromocao.contains(interessado)) 
            throw new RuntimeException("Interessado já cadastrado para promoções");
        interessadosPromocao.add(interessado);
    }

    public void addInteressadoDisponibilidade(Listener interessado){
        if (interessadosDisponibilidade.contains(interessado)) 
            throw new RuntimeException("Interessado já cadastrado para disponibilidade");
        interessadosDisponibilidade.add(interessado);
    }

    public void removeInteressadoPromocao(Listener interessado){
        if (!interessadosPromocao.contains(interessado)) 
            throw new RuntimeException("Interessado não cadastrado para promoções");
        interessadosPromocao.remove(interessado);
    }

    public void removeInteressadoDisponibilidade(Listener interessado){
        if (!interessadosDisponibilidade.contains(interessado)) 
            throw new RuntimeException("Interessado não cadastrado para disponibilidade");
        interessadosDisponibilidade.remove(interessado);
    }

    public void promocao(Double promocao, String cupom){
        this.preco = preco - (preco * promocao);
        notificaPromocao(cupom);
    }

    public void disponibilizar(Double promocao, String cupom){
        if (disponibilidade) throw new RuntimeException("O produto já está disponível.");
        this.disponibilidade = true;
        notificaDisponibilidade();
    }

    public void indisponibilizar(){
        if (!disponibilidade) throw new RuntimeException("O produto já está indisponível.");
        this.disponibilidade = false;
    }

    private void notificaPromocao(String cupom){
        interessadosPromocao.stream()
            .forEach(interessado -> interessado.notificaPromocao(new PromocaoEvent(this.link, cupom)));
    }

    private void notificaDisponibilidade(){
        interessadosDisponibilidade.stream()
            .forEach(interessado -> interessado.notificaDisponibilidade(new DisponibilidadeEvent(this.link, this.frete)));
    }
}

