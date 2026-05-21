package cardapio;

import java.util.ArrayList;
import java.util.List;

public class Cardapio {
    private List<Item> itens = new ArrayList<>();

    public void adicionarItem(Item item) {
        itens.add(item);
    }

    public int tamanho() {
        return itens.size();
    }

    public Iterador criarIterador() {
        return new CardapioIterador(itens);
    }
}
