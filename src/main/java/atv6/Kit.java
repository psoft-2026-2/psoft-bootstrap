package atv6;

import java.util.ArrayList;
import java.util.List;

public class Kit implements Elemento {
    private int id;
    private String nome;
    private String descricao;
    private List<Elemento> elementos;

    public Kit(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.elementos = new ArrayList<>();
    }

    public void addElemento(Elemento e) {
        elementos.add(e);
    }

    public void removeElemento(int id) {
        for (int i = 0; i < elementos.size(); i++) {
            if (elementos.get(i).getId() == id) {
                elementos.remove(i);
                return;
            }
        }
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public double getPreco() {
        double total = 0;
        for (Elemento e : elementos) {
            total += e.getPreco();
        }
        return total;
    }

    @Override
    public String getInfos() {
        StringBuilder sb = new StringBuilder();
        sb.append("Kit: ").append(nome).append(" - ").append(descricao)
                .append(" - R$ ").append(getPreco()).append("\n");
        for (Elemento e : elementos) {
            sb.append("  - ").append(e.getInfos().replace("\n", "\n    ")).append("\n");
        }
        return sb.toString().trim();
    }
}
