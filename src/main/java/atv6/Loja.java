package atv6;

import java.util.ArrayList;
import java.util.List;

public class Loja {
    private String nomeLoja;
    private List<Elemento> elementos;

    public Loja(String nomeLoja) {
        this.nomeLoja = nomeLoja;
        this.elementos = new ArrayList<>();
    }

    public void addElem(Elemento elemento) {
        elementos.add(elemento);
    }

    public void removeElem(int id) {
        for (int i = 0; i < elementos.size(); i++) {
            if (elementos.get(i).getId() == id) {
                elementos.remove(i);
                return;
            }
        }
    }

    public Elemento verElem(int id) {
        for (Elemento e : elementos) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    public double getPrecoElem(int id) {
        Elemento e = verElem(id);
        if (e == null) {
            throw new IllegalArgumentException("Elemento não encontrado: " + id);
        }
        return e.getPreco();
    }
}
