package catalogo;

import java.util.ArrayList;
import java.util.List;

public class Kit implements Item {
    private String nome;
    private List<Item> itens;
    private final String descricao;

    public Kit(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.itens = new ArrayList<>();
    }

    @Override
    public String getNome() {
        return nome;
    }

    public void adicionar(Item item) {
        if (item == null) throw new IllegalArgumentException("Item não pode ser nulo");
        
        if(item == this){
            throw new IllegalArgumentException("Kit nao pode conter a si mesmo");
        }

        if(item instanceof Kit kit && kit.contem(this)){
            throw new IllegalArgumentException("Nao pode criar ciclos entre kits");
        }
        itens.add(item);
    }

    public void remover(Item item) {
        itens.remove(item);
    }

    public List<Item> getComposicao() {
        return List.copyOf(itens);
    }

    @Override
    public double getPreco() {
        double total = 0;

        for (Item item : itens) {
            total += item.getPreco();
        }

        return total;
    }

    @Override 
    public String getDescricao(){
        return descricao;
    }

    private boolean contem(Kit procurado) {

        if (this == procurado) {
            return true;
        }

        for (Item item : itens) {

            if (item instanceof Kit kit) {

                if (kit.contem(procurado)) {
                    return true;
                }
            }
        }

        return false;
    }

}
