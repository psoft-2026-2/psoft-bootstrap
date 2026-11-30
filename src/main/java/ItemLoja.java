public interface ItemLoja {
    Long getId();
    Double getPreco();
     String getDescricao();
    default boolean contem(ItemLoja outro) {
        return this == outro;   
    }
}
