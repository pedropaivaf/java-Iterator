package cardapio;

import java.util.List;

public class CardapioIterador implements Iterador {
    private List<Item> itens;
    private int posicao = 0;

    public CardapioIterador(List<Item> itens) {
        this.itens = itens;
    }

    @Override
    public boolean temProximo() {
        return posicao < itens.size();
    }

    @Override
    public Item proximo() {
        return itens.get(posicao++);
    }
}
