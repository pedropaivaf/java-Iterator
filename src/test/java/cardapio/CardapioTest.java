package cardapio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CardapioTest {

    Cardapio cardapio;

    @BeforeEach
    public void setUp() {
        cardapio = new Cardapio();
        cardapio.adicionarItem(new Item("Frango Grelhado", "Prato Principal", 38.90));
        cardapio.adicionarItem(new Item("Sopa do Dia", "Entrada", 22.00));
        cardapio.adicionarItem(new Item("Pudim", "Sobremesa", 15.50));
    }

    // Percurso basico

    @Test
    public void devePercorrerTodosOsItens() {
        Iterador it = cardapio.criarIterador();
        System.out.println("[ITERATOR] percorrer todos os itens do cardapio");
        int contador = 0;
        while (it.temProximo()) {
            Item item = it.proximo();
            System.out.println("  -> " + item);
            contador++;
        }
        System.out.println("  total percorrido: " + contador + " (esperado: 3)");
        assertEquals(3, contador);
    }

    @Test
    public void deveRetornarPrimeiroItemCorretamente() {
        Iterador it = cardapio.criarIterador();
        System.out.println("[ITERATOR] primeiro item do cardapio");
        Item primeiro = it.proximo();
        System.out.println("  -> " + primeiro + " (esperado: Frango Grelhado)");
        assertEquals("Frango Grelhado", primeiro.getNome());
    }

    @Test
    public void deveRetornarItensNaOrdemDeInsercao() {
        Iterador it = cardapio.criarIterador();
        System.out.println("[ITERATOR] ordem de percurso = ordem de insercao");
        String[] esperados = {"Frango Grelhado", "Sopa do Dia", "Pudim"};
        for (String esperado : esperados) {
            Item item = it.proximo();
            System.out.println("  -> " + item.getNome() + " (esperado: " + esperado + ")");
            assertEquals(esperado, item.getNome());
        }
    }

    // temProximo

    @Test
    public void deveRetornarFalseQuandoNaoHaMaisItens() {
        Iterador it = cardapio.criarIterador();
        System.out.println("[ITERATOR] temProximo() retorna false ao esgotar cardapio");
        while (it.temProximo()) it.proximo();
        boolean resultado = it.temProximo();
        System.out.println("  -> temProximo() apos esgotar: " + resultado + " (esperado: false)");
        assertFalse(resultado);
    }

    @Test
    public void deveRetornarTrueEnquantoHaItens() {
        Iterador it = cardapio.criarIterador();
        System.out.println("[ITERATOR] temProximo() = true antes de esgotar");
        assertTrue(it.temProximo());
        it.proximo();
        assertTrue(it.temProximo());
        it.proximo();
        boolean ainda = it.temProximo();
        System.out.println("  -> temProximo() com 1 restante: " + ainda + " (esperado: true)");
        assertTrue(ainda);
    }

    // Cardapio vazio

    @Test
    public void naoDevePercorrerCardapioVazio() {
        Cardapio vazio = new Cardapio();
        Iterador it = vazio.criarIterador();
        System.out.println("[ITERATOR] cardapio vazio | temProximo() deve ser false");
        boolean resultado = it.temProximo();
        System.out.println("  -> temProximo(): " + resultado + " (esperado: false)");
        assertFalse(resultado);
    }

    // Independencia entre iteradores

    @Test
    public void doisIteradoresDevemSerIndependentes() {
        Iterador it1 = cardapio.criarIterador();
        Iterador it2 = cardapio.criarIterador();
        System.out.println("[ITERATOR] dois iteradores independentes sobre o mesmo cardapio");
        Item primeiroIt1 = it1.proximo();
        it1.proximo(); // avanca it1
        Item primeiroIt2 = it2.proximo();
        System.out.println("  -> it1 apos 2 avancos: " + it1.proximo().getNome() + " (esperado: Pudim)");
        System.out.println("  -> it2 no inicio: " + primeiroIt2.getNome() + " (esperado: Frango Grelhado)");
        assertEquals("Frango Grelhado", primeiroIt1.getNome());
        assertEquals("Frango Grelhado", primeiroIt2.getNome());
    }
}
