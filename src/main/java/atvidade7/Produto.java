package atvidade7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Produto
 */
public class Produto {
    private String nome; 
    private double preco; 
    private String link; 
    private boolean disponivel; 
    private Map<TipoEvento, List<Observador>> observadores;
    
    public Produto(String nome, double preco, String link, boolean disponivel) {
        this.nome = nome;
        this.preco = preco;
        this.link = link;
        this.disponivel = disponivel;
        this.observadores = new  HashMap<>();

        for(TipoEvento tipo: TipoEvento.values()){
            this.observadores.put(tipo, new ArrayList<>()); 
        }

    } 

    public void adicionarObs(TipoEvento tipoEvento, Observador observador ){
        this.observadores.get(tipoEvento).add(observador); 
    }

    public void retirarObservador(TipoEvento tipoEvento, Observador obs){
        this.observadores.get(tipoEvento).remove(obs); 
    }

    public void setDisponivel(boolean disponivel){
        boolean ficouDisponivel = !this.disponivel && disponivel; 
        this.disponivel = disponivel; 

        if (ficouDisponivel) {
            EventoProduto evento = new EventoProduto(this, TipoEvento.DISPONIVEL, 0.0, "Nacional", null); 
            notificacao(evento); 
            
        }
    }

    public void aplicarPromocao(double novopreco, String codigoPromocional){
        this.preco = novopreco; 
        EventoProduto evento = new EventoProduto(this, TipoEvento.PROMOCAO, 0.0, "Nacional", codigoPromocional); 
        notificacao(evento);
    }

    public  void notificacao(EventoProduto evento) {
        List<Observador> inscritos = this.observadores.get(evento.getTipoEvento()); 
        if (inscritos != null) {
            for (Observador obs : inscritos){
                obs.atualizar(evento);
            }
        }
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getLink() {
        return link;
    }

    public boolean isDisponivel() {
        return disponivel;
    }


    
    }



