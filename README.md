# Cardápio de Restaurante

Sistema que percorre os itens de um cardápio de forma sequencial, sem expor como a lista é armazenada internamente.

## Domínio

Um restaurante possui um cardápio com itens de diferentes categorias (prato principal, entrada, sobremesa). O sistema precisa navegar pelos itens um a um — em ordem, verificando se há próximo e obtendo o atual — sem que o cliente manipule a lista diretamente.

## Padrão aplicado

**Iterator** — a interface `Iterador` define `temProximo()` e `proximo()`. A classe `CardapioIterador` implementa a navegação sobre a lista interna do `Cardapio`. O cliente itera sem conhecer a estrutura de dados subjacente, e múltiplos iteradores sobre o mesmo cardápio são totalmente independentes.

## Como rodar

```bash
cd java-Iterator
mvn test
```

7 testes passando.

## Diagrama de classes

![Diagrama de Classes](DiagramaDeClasses.png)
