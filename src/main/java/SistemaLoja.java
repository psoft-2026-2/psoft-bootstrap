
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;


public class SistemaLoja {
    private Map<Long, ItemLoja> catalogo;

    public SistemaLoja(){
        this.catalogo = new LinkedHashMap<>();     
    }
    
    public void cadastrarItem(ItemLoja item){
        if (catalogo.containsKey(item.getId()))
            throw new IllegalArgumentException("Este item já está cadastrado.");
        else catalogo.put(item.getId(), item);
    }

    public void removerItem(Long id){
         ItemLoja item = buscar(id);
         boolean emUso = catalogo.values().stream()
            .anyMatch(i -> i != item && i.contem(item));
        
        if (emUso)
            throw new IllegalStateException("O item está dentro de um kit");
        catalogo.remove(id);

        
    }

     public void adicionarAoKit(Long idKit, Long idProduto) {
        ItemLoja item = buscar(idProduto);
        Kit kit = buscarKit(idKit);
        kit.addItem(item);  
    }

    public void removerDoKit(Long idKit, Long idProduto){
        Kit kit = buscarKit(idKit);
        kit.remove(buscar(idProduto));
    }
    
    private Kit buscarKit(Long id){
        ItemLoja item = buscar(id);
        if (!(item instanceof Kit kit))
            throw new IllegalArgumentException("O item " + id + " não é um kit");
        return kit;
    }

     private ItemLoja buscar(Long id) {
        ItemLoja item = catalogo.get(id);
        if (item == null) throw new NoSuchElementException("Item não encontrado: " + id);
        return item;
    }
}
